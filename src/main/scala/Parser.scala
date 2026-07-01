import enums.{InstructionEnum, OrientationEnum}
import models.{Coordinates, Garden, LawnMower}

object Parser {
  private def parseInt(s: String): Either[String, Int] =
    s.toIntOption.toRight(s"Invalid number: '$s'")

  def parseGarden(line: String): Either[String, Garden] = line.split(" ").toList match {
    case List(widthStr, heightStr) =>
      for {
        width <- parseInt(widthStr)
        height <- parseInt(heightStr)
      } yield Garden(height, width)
    case _ => Left(s"Invalid garden format line: '$line'")
  }

  def parseLawnMower(line: String): Either[String, LawnMower] = line.split(" ").toList match {
    case List(xStr, yStr, orientationStr) =>
      for {
        x <- parseInt(xStr)
        y <- parseInt(yStr)
        orientation <- OrientationEnum.fromShorthand(orientationStr)
      } yield LawnMower(Coordinates(x, y), orientation)
    case _ => Left(s"Invalid mower positioning line: '$line'")
  }

  def parseInstructions(line: String): Either[String, List[InstructionEnum]] = {
    line.trim.map(c => InstructionEnum.fromShorthand(c.toString)).toList
      .foldRight[Either[String, List[InstructionEnum]]](Right(Nil)) { (elem, acc) =>
        for (list <- acc; item <- elem) yield item :: list
      }
  }
}
