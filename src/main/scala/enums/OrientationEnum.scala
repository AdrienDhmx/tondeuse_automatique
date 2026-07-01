package enums

enum OrientationEnum(val shorthand: String) {
  case NORTH extends OrientationEnum("N")
  case EAST extends OrientationEnum("E")
  case SOUTH extends OrientationEnum("S")
  case WEST extends OrientationEnum("W")

  def nextOrientation: OrientationEnum =
    OrientationEnum.fromOrdinal((this.ordinal + 1) % 4)

  def previousOrientation: OrientationEnum =
    OrientationEnum.fromOrdinal((this.ordinal + 3) % 4)

  override def toString: String = shorthand
}

object OrientationEnum {
  def fromShorthand(s: String): Either[String, OrientationEnum] =
    OrientationEnum.values.find(_.shorthand == s)
      .toRight(s"Invalid orientation $s, should be one of N, E, S, W")
}
