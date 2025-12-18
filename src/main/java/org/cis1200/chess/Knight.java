package org.cis1200.chess;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.TreeSet;

public class Knight extends Piece {
    public static final String WHITE_IMG_FILE = "files/whiteKnight.png";
    public static final String BLACK_IMG_FILE = "files/blackKnight.png";

    private static BufferedImage whiteImg;
    private static BufferedImage blackImg;



    public Knight(int row, int col, boolean isWhite) {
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
        //jump top right right
        checkPosition(row - 1, col + 2, board);

        //jump top top right
        checkPosition(row - 2, col + 1, board);

        //jump top top left
        checkPosition(row - 2, col - 1, board);

        //jump top left left
        checkPosition(row - 1, col - 2, board);

        //jump bottom left left
        checkPosition(row + 1, col - 2, board);

        //jump bottom bottom left
        checkPosition(row + 2, col - 1, board);

        //jump bottom bottom right
        checkPosition(row + 2, col + 1, board);

        //jump bottom right right
        checkPosition(row + 1, col + 2, board);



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
        return 'N';
    }



    @Override
    public void draw(Graphics g) {
        BufferedImage imgToUse = this.getColorWhite() ? whiteImg : blackImg;
        g.drawImage(imgToUse, this.getPy(), this.getPx(), TILE_SIZE, TILE_SIZE, null);
    }
}
