ThisBuild / version := "0.2.0"
ThisBuild / scalaVersion := "3.4.2"
ThisBuild / organization := "com.vers"

lazy val root = (project in file("."))
  .settings(
    name := "taskmanager-sdk",
    libraryDependencies ++= Seq(
      "com.lihaoyi" %% "upickle" % "4.0.2",
      "org.scalatest" %% "scalatest" % "3.2.19" % Test
    )
  )
