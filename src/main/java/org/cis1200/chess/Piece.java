package org.cis1200.chess;

import java.awt.*;
import java.util.TreeSet;

public abstract class Piece {

    private int row;
    private int col;
    private boolean isWhite;
    public static final int TILE_SIZE = 64;
    private boolean hasMoved;
    private TreeSet<Position> candidateMoves;

    public Piece(int row, int col, boolean isWhite) {
        this.row = row;
        this.col = col;
        this.isWhite = isWhite;
        hasMoved = false;
        candidateMoves = new TreeSet<Position>();
    }

    public void addCandidateMoves(Position p) {
        candidateMoves.add(new Position(p.row(), p.col()));
    }

    public void clearCandidateMoves() {
        candidateMoves.clear();
    }

    public TreeSet<Position> getCandidateMoves() {
        return candidateMoves;
    }

    //getters
    public int getRow() {
        return row;
    }

    public int getPx() {
        return row * TILE_SIZE;
    }

    public int getCol() {
        return col;
    }

    public int getPy() {
        return col * TILE_SIZE;
    }

    public boolean getColorWhite() {
        return isWhite;
    }


    //setters
    public void setColorWhite(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public boolean getHasMoved() {
        return hasMoved;
    }

    public void setMoved() {
        hasMoved = true;
    }


    public abstract TreeSet<Position> getLegalMoves(Piece[][] board);

    public TreeSet<Position> getAttackedSquares(Piece[][] board) {
        //Most pieces except for pawns attack the same squares that they move to
        return getLegalMoves(board);
    }

    //gets the Letter abbrev of each character for displaying game state
    public abstract Character getLetter();

    /**
     * Default draw method that provides how the object should be drawn in the
     * GUI. This method does not draw anything. Subclass should override this
     * method based on how their object should appear.
     *
     * @param g The <code>Graphics</code> context used for drawing the object.
     *          Remember graphics contexts that we used in OCaml, it gives the
     *          context in which the object should be drawn (a canvas, a frame,
     *          etc.)
     */
    public abstract void draw(Graphics g);

}
