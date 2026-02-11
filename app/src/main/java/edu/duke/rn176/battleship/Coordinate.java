package edu.duke.rn176.battleship;

public class Coordinate {
    private final int row;
    private final int column;

    /**
     * Constructor for row and column
     *
     * @param row    row index
     * @param column col index
     */
    public Coordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Construct coordinate for 2-character string
     *
     * @param descr 2-character string
     */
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

    /**
     * getter for row
     *
     * @return row
     */
    public int getRow() {
        return row;
    }

    /**
     * getter for column
     *
     * @return column
     */
    public int getColumn() {
        return column;
    }

    /**
     * override equals
     *
     * @param o input coordinate
     * @return two coordinates are equal or not
     */
    @Override
    public boolean equals(Object o) {
        if (o.getClass().equals(getClass())) {
            Coordinate c = (Coordinate) o;
            return row == c.row && column == c.column;
        }
        return false;
    }

    /**
     * String Representation
     *
     * @return String representation in format "(row, column)"
     */
    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }

    /**
     *
     * @return hash of toString
     */
    @Override
    public int hashCode() {
        return toString().hashCode();
    }
}
