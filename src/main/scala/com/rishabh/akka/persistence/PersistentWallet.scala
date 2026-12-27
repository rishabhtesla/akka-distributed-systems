package com.rishabh.akka.persistence

import akka.actor.typed.{ActorRef, Behavior}
import akka.persistence.typed.PersistenceId
import akka.persistence.typed.scaladsl.{Effect, EventSourcedBehavior}
import scala.math.BigDecimal

/**
 * Event-sourced wallet. State is rebuilt by replaying events after restart, so
 * processed operation IDs and balance survive only when a durable journal is used.
 */
object PersistentWallet {
  sealed trait Command
  final case class Credit(operationId: String, amount: BigDecimal, replyTo: ActorRef[Reply]) extends Command
  final case class GetBalance(replyTo: ActorRef[Reply]) extends Command

  sealed trait Reply
  final case class Accepted(balance: BigDecimal) extends Reply
  final case class Duplicate(balance: BigDecimal) extends Reply
  final case class Rejected(reason: String) extends Reply
  final case class CurrentBalance(balance: BigDecimal) extends Reply

  sealed trait Event
  final case class Credited(operationId: String, amount: BigDecimal) extends Event

  final case class State(balance: BigDecimal, processedOperations: Set[String]) {
    def applyEvent(event: Event): State = event match {
      case Credited(operationId, amount) =>
        copy(balance = balance + amount, processedOperations = processedOperations + operationId)
    }
  }

  def apply(entityId: String): Behavior[Command] = EventSourcedBehavior[Command, Event, State](
    persistenceId = PersistenceId.ofUniqueId("persistent-wallet-" + entityId),
    emptyState = State(BigDecimal(0), Set.empty),
    commandHandler = (state, command) => command match {
      case Credit(_, amount, replyTo) if amount <= 0 =>
        replyTo ! Rejected("amount must be positive")
        Effect.none
      case Credit(operationId, _, replyTo) if state.processedOperations.contains(operationId) =>
        replyTo ! Duplicate(state.balance)
        Effect.none
      case Credit(operationId, amount, replyTo) =>
        Effect.persist(Credited(operationId, amount)).thenRun { next =>
          // Reply after persistence transition so callers do not see accepted
          // state before this actor's event-sourced state has advanced.
          replyTo ! Accepted(next.balance)
        }
      case GetBalance(replyTo) =>
        replyTo ! CurrentBalance(state.balance)
        Effect.none
    },
    eventHandler = (state, event) => state.applyEvent(event)
  )
}
