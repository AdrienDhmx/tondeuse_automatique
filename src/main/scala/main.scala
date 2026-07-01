import models.{Garden, LawnMower}

import scala.io.Source
import scala.util.Using

@main
def main(file: String = "src/main/resources/instructions"): Unit = {
  val mowers = runFromFile(file)

  mowers match {
    case Right(finalMowers) => finalMowers.foreach(println)
    case Left(errorMessage) => println(s"Application Error: $errorMessage")
  }
}


def runFromFile(instructionFile: String): Either[String, List[LawnMower]] = {
  for {
    lines <- readInstructionFile(instructionFile)
    garden <- Parser.parseGarden(lines.headOption.getOrElse(""))
    mowers <- processMowers(lines.tail, garden)
  } yield mowers
}

def readInstructionFile(filePath: String): Either[String, List[String]] =
  Using(Source.fromFile(filePath))(_.getLines().filter(_.nonEmpty).toList)
    .toEither
    .left.map(ex => s"Failed to read file: ${ex.getMessage}")


def processMowers(lines: List[String], garden: Garden): Either[String, List[LawnMower]] = {
  lines.grouped(2).toList.map {
    case List(positionLine, instructionsLine) =>
      for {
        mower <- Parser.parseLawnMower(positionLine)
        instructions <- Parser.parseInstructions(instructionsLine)
      } yield mower.move(instructions, garden)
    case _ =>
      Left("File parsing error: each mower must have two lines (position and instructions)")
  }.foldRight[Either[String, List[LawnMower]]](Right(Nil)) { (elem, acc) =>
    for (list <- acc; item <- elem) yield item :: list
  }
}

