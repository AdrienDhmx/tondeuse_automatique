package models

import enums.InstructionEnum.{MOVE_FORWARD, TURN_LEFT, TURN_RIGHT}
import enums.{InstructionEnum, OrientationEnum}

case class LawnMower(position: Coordinates, orientation: OrientationEnum) {

  def move(instructions: List[InstructionEnum], garden: Garden): LawnMower =
    instructions.foldLeft(this)((mower, instruction) => mower.execute(instruction, garden))

  private def execute(instruction: InstructionEnum, garden: Garden): LawnMower = instruction match {
    case TURN_LEFT => copy(orientation = orientation.previousOrientation)
    case TURN_RIGHT => copy(orientation = orientation.nextOrientation)
    case MOVE_FORWARD =>
      val nextPos = position.move(orientation)
      if (nextPos.isWithin(garden)) copy(position = nextPos) else this
  }

  override def toString: String = s"$position $orientation"
}
