package com.rishabh.akka.actors

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors
import scala.math.BigDecimal

/**
 * Typed actor with one owner for mutable business state. Messages are processed
 * sequentially by this actor, so no synchronized block is needed for balance.
 */
object WalletActor {
  sealed trait Command
  final case class Credit(operationId: String, amount: BigDecimal, replyTo: ActorRef[Reply]) extends Command
  final case class GetBalance(replyTo: ActorRef[Reply]) extends Command

  sealed trait Reply
  final case class Accepted(balance: BigDecimal) extends Reply
  final case class Duplicate(balance: BigDecimal) extends Reply
  final case class Rejected(reason: String) extends Reply
  final case class CurrentBalance(balance: BigDecimal) extends Reply

  private final case class State(balance: BigDecimal, processedOperations: Set[String])

  def apply(): Behavior[Command] = running(State(BigDecimal(0), Set.empty))

  private def running(state: State): Behavior[Command] = Behaviors.receiveMessage {
    case Credit(operationId, amount, replyTo) if amount <= 0 =>
      replyTo ! Rejected("amount must be positive")
      Behaviors.same

    case Credit(operationId, _, replyTo) if state.processedOperations.contains(operationId) =>
      // A retry after an uncertain response returns the original state rather than
      // adding money a second time. Actor confinement alone does not give idempotency.
      replyTo ! Duplicate(state.balance)
      Behaviors.same

    case Credit(operationId, amount, replyTo) =>
      val next = state.copy(
        balance = state.balance + amount,
        processedOperations = state.processedOperations + operationId
      )
      replyTo ! Accepted(next.balance)
      running(next)

    case GetBalance(replyTo) =>
      replyTo ! CurrentBalance(state.balance)
      Behaviors.same
  }
}
