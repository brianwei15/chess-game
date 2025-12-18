package org.cis1200.chess;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.TreeSet;

public class King extends Piece {
    public static final String WHITE_IMG_FILE = "files/whiteKing.png";
    public static final String BLACK_IMG_FILE = "files/blackKing.png";

    private static BufferedImage whiteImg;
    private static BufferedImage blackImg;


    public King(int row, int col, boolean isWhite) {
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


        //ORDER IS IN DIRECTION OF UNIT CIRCLE
        //right
        checkPosition(row, col + 1, board);

        //top right
        checkPosition(row - 1, col + 1, board);

        //top
        checkPosition(row - 1, col, board);

        //top left
        checkPosition(row - 1, col - 1, board);

        //left
        checkPosition(row, col - 1, board);

        //bottom left
        checkPosition(row + 1, col - 1, board);

        //bottom
        checkPosition(row + 1, col, board);

        //bottom right
        checkPosition(row + 1, col + 1, board);

        return getCandidateMoves();


    }

    private void checkPosition(int r, int c, Piece[][] board) {
        if (r >= 0 && r < 8 && c >= 0 && c < 8) {
            //move piece to location if location is empty or contains a piece of opposite color
            if (board[r][c] == null) {
                addCandidateMoves(new Position(r, c));
            } else {
                Piece opp = board[r][c];
                if (opp.getColorWhite() != getColorWhite()) {
                    addCandidateMoves(new Position(r, c));
                }
            }
        }
    }

    @Override
    public Character getLetter() {
        return 'K';
    }



    @Override
    public void draw(Graphics g) {
        BufferedImage imgToUse = this.getColorWhite() ? whiteImg : blackImg;
        g.drawImage(imgToUse, this.getPy(), this.getPx(), TILE_SIZE, TILE_SIZE, null);
    }
}
