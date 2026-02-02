package edu.duke.rn176.battleship;

import java.util.Objects;

public class Placement {
  private final Coordinate where;
  private final char orientation;

  public Placement(Coordinate where, char orientation) {
    this.where = where;
    this.orientation = Character.toUpperCase(orientation);
  }

  public Placement(String descr) {
    if (descr == null || descr.length() != 3) {
      throw new IllegalArgumentException("Placement input error");
    }
    this.where = new Coordinate(descr.substring(0, 2));
    this.orientation = Character.toUpperCase(descr.charAt(2));
  }

  public Coordinate getWhere() {
    return where;
  }

  public char getOrientation() {
    return orientation;
  }

  public String toString() {
    return where.toString() + orientation;
  }

  @Override
  public boolean equals(Object o) {
    if (o.getClass().equals(getClass())) {
      Placement p = (Placement) o;
      return where.equals(p.where) && orientation == p.orientation;
    }
    return false;
  }

  @Override
  public int hashCode() {
    return Objects.hash(where, orientation);
  }
}
