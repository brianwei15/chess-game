package org.cis1200.chess;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.TreeSet;

public class Bishop extends Piece {
    public static final String WHITE_IMG_FILE = "files/whiteBishop.png";
    public static final String BLACK_IMG_FILE = "files/blackBishop.png";

    private static BufferedImage whiteImg;
    private static BufferedImage blackImg;


    public Bishop(int row, int col, boolean isWhite) {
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

        int r = row - 1;
        int c = col - 1;
        //diagonal up and left
        while (r >= 0 && c >= 0) {
            if (board[r][c] == null) {
                addCandidateMoves(new Position(r, c));
            } else {
                Piece opp = board[r][c];
                if (opp.getColorWhite() != isWhite) {
                    addCandidateMoves(new Position(r, c));
                }
                break;
            }
            r--;
            c--;
        }

        r = row + 1;
        c = col + 1;
        //diagonal down and right
        while (r < 8 && c < 8) {
            if (board[r][c] == null) {
                addCandidateMoves(new Position(r, c));
            } else {
                Piece opp = board[r][c];
                if (opp.getColorWhite() != isWhite) {
                    addCandidateMoves(new Position(r, c));
                }
                break;
            }
            r++;
            c++;
        }

        c = col + 1;
        r = row - 1;
        //diagonal up and right
        while (r >= 0 && c < 8) {
            if (board[r][c] == null) {
                addCandidateMoves(new Position(r, c));
            } else {
                Piece opp = board[r][c];
                if (opp.getColorWhite() != isWhite) {
                    addCandidateMoves(new Position(r, c));
                }
                break;
            }
            c++;
            r--;
        }

        c = col - 1;
        r = row + 1;
        //diagonal down and left
        while (r < 8 && c >= 0) {
            if (board[r][c] == null) {
                addCandidateMoves(new Position(r, c));
            } else {
                Piece opp = board[r][c];
                if (opp.getColorWhite() != isWhite) {
                    addCandidateMoves(new Position(r, c));
                }
                break;
            }
            c--;
            r++;
        }

        return getCandidateMoves();


    }

    @Override
    public Character getLetter() {
        return 'B';
    }


    @Override
    public void draw(Graphics g) {
        BufferedImage imgToUse = this.getColorWhite() ? whiteImg : blackImg;
        g.drawImage(imgToUse, this.getPy(), this.getPx(), TILE_SIZE, TILE_SIZE, null);
    }


}
