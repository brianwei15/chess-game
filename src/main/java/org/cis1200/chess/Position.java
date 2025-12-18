package org.cis1200.chess;

public record Position(int row, int col) implements Comparable<Position> {

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Position other)) {
            return false;
        }
        return this.row == other.row && this.col == other.col;
    }

    @Override
    public int compareTo(Position other) {
        if (this.row != other.row) {
            return Integer.compare(this.row, other.row);
        }
        return Integer.compare(this.col, other.col);
    }

    @Override
    public String toString() {
        return "Position(" + row + ", " + col + ")";
    }
}