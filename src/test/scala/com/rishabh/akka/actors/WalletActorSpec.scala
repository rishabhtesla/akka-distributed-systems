package com.rishabh.akka.actors

import akka.actor.testkit.typed.scaladsl.ScalaTestWithActorTestKit
import org.scalatest.wordspec.AnyWordSpecLike

class WalletActorSpec extends ScalaTestWithActorTestKit with AnyWordSpecLike {
  "WalletActor" should {
    "apply one operation ID once even when the caller retries" in {
      val wallet = spawn(WalletActor())
      val probe = createTestProbe[WalletActor.Reply]()

      wallet ! WalletActor.Credit("operation-1", BigDecimal(10), probe.ref)
      probe.expectMessage(WalletActor.Accepted(BigDecimal(10)))

      wallet ! WalletActor.Credit("operation-1", BigDecimal(10), probe.ref)
      probe.expectMessage(WalletActor.Duplicate(BigDecimal(10)))

      wallet ! WalletActor.GetBalance(probe.ref)
      probe.expectMessage(WalletActor.CurrentBalance(BigDecimal(10)))
    }

    "reject invalid credits without changing state" in {
      val wallet = spawn(WalletActor())
      val probe = createTestProbe[WalletActor.Reply]()

      wallet ! WalletActor.Credit("operation-1", BigDecimal(-1), probe.ref)
      probe.expectMessage(WalletActor.Rejected("amount must be positive"))
      wallet ! WalletActor.GetBalance(probe.ref)
      probe.expectMessage(WalletActor.CurrentBalance(BigDecimal(0)))
    }
  }
}
