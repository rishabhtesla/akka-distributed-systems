package com.rishabh.akka.cluster

import akka.actor.typed.ActorSystem
import akka.cluster.sharding.typed.scaladsl.{ClusterSharding, Entity, EntityTypeKey}
import com.rishabh.akka.persistence.PersistentWallet

/**
 * Cluster Sharding assigns one active persistent wallet entity per entity ID.
 * Actual multi-node/rebalance tests require a cluster runtime, listed on roadmap.
 */
object WalletSharding {
  val TypeKey: EntityTypeKey[PersistentWallet.Command] =
    EntityTypeKey[PersistentWallet.Command]("PersistentWallet")

  def initialize(system: ActorSystem[_]): ClusterSharding = {
    val sharding = ClusterSharding(system)
    sharding.init(Entity(TypeKey) { entityContext =>
      PersistentWallet(entityContext.entityId)
    })
    sharding
  }
}
