package org.cis1200.chess;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.TreeSet;

public class Pawn extends Piece {
    public static final String WHITE_IMG_FILE = "files/whitePawn.png";
    public static final String BLACK_IMG_FILE = "files/blackPawn.png";

    private static BufferedImage whiteImg;
    private static BufferedImage blackImg;



    public Pawn(int row, int col, boolean isWhite) {
        super(row, col, isWhite);


        try {
            if (whiteImg == null) {
                whiteImg = ImageIO.read(new File(WHITE_IMG_FILE));
            }
            if (blackImg == null) {
                blackImg = ImageIO.read(new File(BLACK_IMG_FILE));
            }
        } catch (IOException e) {
            System.out.println("Internal Error:" + e.getMessage());
        }
    }

    @Override
    public TreeSet<Position> getLegalMoves(Piece[][] board) {
        clearCandidateMoves();
        int row = getRow();
        int col = getCol();
        boolean isWhite = getColorWhite();

        if (isWhite) {
            //PAWN IS WHITE
            if (row >= 1 && board[row - 1][col] == null) {
                addCandidateMoves(new Position(row - 1, col));
            }
            if  (!getHasMoved() && board[row - 1][col] == null && board[row - 2][col] == null) {
                addCandidateMoves(new Position(row - 2, col));
            }

            //CAPTURING
            if (row >= 1 && col >= 1 && row < 7 && col < 7) {
                //CAPTURING DIAGONALLY LEFT UP
                Piece opp = board[row - 1][col - 1];
                if (opp != null && !opp.getColorWhite()) {
                    addCandidateMoves(new Position(row - 1, col - 1));
                }
                //CAPTURING DIAGONALLY RIGHT UP
                opp = board[row - 1][col + 1];
                if (opp != null && !opp.getColorWhite()) {
                    addCandidateMoves(new Position(row - 1, col + 1));
                }
            }

        } else {
            // PAWN IS BLACK
            if (row <= 6 && board[row + 1][col] == null) {
                addCandidateMoves(new Position(row + 1, col));
            }
            if  (!getHasMoved() && board[row + 1][col] == null && board[row + 2][col] == null) {
                addCandidateMoves(new Position(row + 2, col));
            }

            //CAPTURING
            if (row >= 1 && row < 7 && col >= 1 && col < 7) {
                //CAPTURING DIAGONALLY LEFT DOWN
                Piece opp = board[row + 1][col - 1];
                if (opp != null && opp.getColorWhite()) {
                    addCandidateMoves(new Position(row + 1, col - 1));
                }
                //CAPTURING DIAGONALLY RIGHT DOWN
                opp = board[row + 1][col + 1];
                if (opp != null && opp.getColorWhite()) {
                    addCandidateMoves(new Position(row + 1, col + 1));
                }
            }

        }

        return getCandidateMoves();


    }

    @Override
    public TreeSet<Position> getAttackedSquares(Piece[][] board) {
        TreeSet<Position> attackedSquares = new TreeSet<Position>();
        int row = getRow();
        int col = getCol();
        boolean isWhite = getColorWhite();

        if (isWhite) {
            if (row >= 1 && col >= 1 && row < 7 && col < 7) {
                //CAPTURING DIAGONALLY LEFT UP
                Piece opp = board[row - 1][col - 1];
                if (opp != null && !opp.getColorWhite()) {
                    attackedSquares.add(new Position(row - 1, col - 1));
                }
                //CAPTURING DIAGONALLY RIGHT UP
                opp = board[row - 1][col + 1];
                if (opp != null && !opp.getColorWhite()) {
                    attackedSquares.add(new Position(row - 1, col + 1));
                }
            }

        } else {
            if (row >= 1 && row < 7 && col >= 1 && col < 7) {
                //CAPTURING DIAGONALLY LEFT DOWN
                Piece opp = board[row + 1][col - 1];
                if (opp != null && opp.getColorWhite()) {
                    attackedSquares.add(new Position(row + 1, col - 1));
                }
                //CAPTURING DIAGONALLY RIGHT DOWN
                opp = board[row + 1][col + 1];
                if (opp != null && opp.getColorWhite()) {
                    attackedSquares.add(new Position(row + 1, col + 1));
                }
            }
        }
        return attackedSquares;

    }

    @Override
    public Character getLetter() {
        return 'P';
    }


    @Override
    public void draw(Graphics g) {
        BufferedImage imgToUse = this.getColorWhite() ? whiteImg : blackImg;
        g.drawImage(imgToUse, this.getPy(), this.getPx(), TILE_SIZE, TILE_SIZE, null);
    }
}
