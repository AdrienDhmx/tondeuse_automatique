import sbt.Keys.libraryDependencies

ThisBuild / scalaVersion := "3.8.3"

lazy val root = (project in file("."))
  .settings(
    name := "tondeuse_automatique",
    libraryDependencies += "org.typelevel" %% "cats-core" % "2.13.0",
    libraryDependencies += "org.scalameta" %% "munit" % "1.3.3" % Test
  )
