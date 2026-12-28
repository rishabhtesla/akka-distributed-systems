# Akka Code Index

| Concept | Source | Tests |
|---|---|---|
| Typed protocol and actor-owned state | [WalletActor](src/main/scala/com/rishabh/akka/actors/WalletActor.scala) | [WalletActorSpec](src/test/scala/com/rishabh/akka/actors/WalletActorSpec.scala) |
| Idempotent operation IDs | [WalletActor.Credit](src/main/scala/com/rishabh/akka/actors/WalletActor.scala) | [WalletActorSpec](src/test/scala/com/rishabh/akka/actors/WalletActorSpec.scala) |
| Supervision/restart | [UnstableWorker](src/main/scala/com/rishabh/akka/actors/UnstableWorker.scala) | [SupervisionSpec](src/test/scala/com/rishabh/akka/actors/SupervisionSpec.scala) |
| Demand pipeline | [BackpressurePipeline](src/main/scala/com/rishabh/akka/streams/BackpressurePipeline.scala) | [BackpressurePipelineSpec](src/test/scala/com/rishabh/akka/streams/BackpressurePipelineSpec.scala) |
| Event-sourced wallet | [PersistentWallet](src/main/scala/com/rishabh/akka/persistence/PersistentWallet.scala) | Compiler checked; durable journal test planned |
| Cluster sharding bootstrap | [WalletSharding](src/main/scala/com/rishabh/akka/cluster/WalletSharding.scala) | Multi-node test planned |
| Beginner examples | [Chapter examples](chapters) | Compiler checked by sbt |
| Child actor ownership | [CourseActors](src/main/scala/com/rishabh/akka/actors/CourseActors.scala) | [ActorCourseSpec](src/test/scala/com/rishabh/akka/actors/ActorCourseSpec.scala) |
| Actor timer and stash | [TimerAndStashActors](src/main/scala/com/rishabh/akka/actors/TimerAndStashActors.scala) | [ActorCourseSpec](src/test/scala/com/rishabh/akka/actors/ActorCourseSpec.scala) |
| Stop and watch | `CourseCounter.Stop` | `ActorCourseSpec` termination test |
