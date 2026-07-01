package enums

enum InstructionEnum(val shorthand: String) {
  case TURN_LEFT extends InstructionEnum("G")
  case TURN_RIGHT extends InstructionEnum("D")
  case MOVE_FORWARD extends InstructionEnum("A")

  override def toString: String = shorthand
}

object InstructionEnum {

  def fromShorthand(s: String): Either[String, InstructionEnum] =
    InstructionEnum.values.find(_.shorthand == s)
      .toRight(s"Invalid instruction $s, should be one of G, D, A")
}