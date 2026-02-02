package edu.duke.rn176.battleship;

public class Coordinate {
  private final int row;
  private final int column;

  public Coordinate(int row, int column) {
    this.row = row;
    this.column = column;
  }

  public Coordinate(String descr) {
    if (descr == null || descr.length() != 2) {
      throw new IllegalArgumentException("Coordinate input not valid");
    }
    char rowLetter = Character.toUpperCase(descr.charAt(0));
    char colNum = descr.charAt(1);
    if (rowLetter < 'A' || rowLetter > 'Z') {
      throw new IllegalArgumentException("row letter not valid");
    }
    if (colNum < '0' || colNum > '9') {
      throw new IllegalArgumentException("column letter not valid");
    }
    this.row = rowLetter - 'A';
    this.column = colNum - '0';
  }

  public int getRow() {
    return row;
  }

  public int getColumn() {
    return column;
  }

  @Override
  public boolean equals(Object o) {
    if (o.getClass().equals(getClass())) {
      Coordinate c = (Coordinate) o;
      return row == c.row && column == c.column;
    }
    return false;
  }

  @Override
  public String toString() {
    return "(" + row + ", " + column + ")";
  }

  @Override
  public int hashCode() {
    return toString().hashCode();
  }
}
