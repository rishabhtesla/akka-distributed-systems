ThisBuild / scalaVersion := "2.13.12"
ThisBuild / organization := "com.rishabh.akka"
ThisBuild / version := "0.1.0-SNAPSHOT"

val akkaVersion = "2.6.21"
val scalaTestVersion = "3.2.18"

lazy val root = (project in file("."))
  .settings(
    name := "akka-distributed-systems",
    libraryDependencies ++= Seq(
      "com.typesafe.akka" %% "akka-actor-typed" % akkaVersion,
      "com.typesafe.akka" %% "akka-stream" % akkaVersion,
      "com.typesafe.akka" %% "akka-persistence-typed" % akkaVersion,
      "com.typesafe.akka" %% "akka-cluster-typed" % akkaVersion,
      "com.typesafe.akka" %% "akka-cluster-sharding-typed" % akkaVersion,
      "com.typesafe.akka" %% "akka-actor-testkit-typed" % akkaVersion % Test,
      "com.typesafe.akka" %% "akka-stream-testkit" % akkaVersion % Test,
      "com.typesafe.akka" %% "akka-persistence-typed" % akkaVersion % Test,
      "org.scalatest" %% "scalatest" % scalaTestVersion % Test
    ),
    Compile / unmanagedSourceDirectories ++= {
      val chapterRoot = baseDirectory.value / "chapters"
      Option(chapterRoot.listFiles()).toSeq.flatten
        .filter(_.isDirectory)
        .map(_ / "code")
        .filter(_.isDirectory)
    },
    Test / fork := true
  )
