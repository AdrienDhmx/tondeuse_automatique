package models

import enums.OrientationEnum
import enums.OrientationEnum.{EAST, NORTH, SOUTH, WEST}

case class Coordinates(x: Int, y: Int) {

  def move(orientation: OrientationEnum, step: Int = 1): Coordinates = orientation match {
    case NORTH => copy(y = y + step)
    case EAST => copy(x = x + step)
    case SOUTH => copy(y = y - step)
    case WEST => copy(x = x - step)
  }

  def isWithin(garden: Garden): Boolean =
    x >= 0 && x <= garden.width && y >= 0 && y <= garden.height

  override def toString: String = s"$x $y"
}
