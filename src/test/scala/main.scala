import enums.OrientationEnum.{EAST, NORTH}
import models.{Coordinates, LawnMower}
import munit.FunSuite

class main extends FunSuite:

  test("Mowers should move according to instructions") {
    val instructionFile = "src/test/resources/instructions"

    val result = runFromFile(instructionFile)

    assertEquals(
      Right(List(
        LawnMower(Coordinates(1, 3), NORTH),
        LawnMower(Coordinates(4, 2), EAST),
      )),
      result
    )
  }

  test("Should fail with message if file is not found") {
    val instructionFile = ""

    val result = runFromFile(instructionFile)

    assertEquals(
      Left("Failed to read file:  (No such file or directory)"),
      result
    )
  }
