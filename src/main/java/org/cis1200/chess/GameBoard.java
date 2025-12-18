package org.cis1200.chess;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.TreeSet;



public class GameBoard extends JPanel {
    private Chess chess;
    private JLabel status;

    private static final int TILE_SIZE = 64;
    private static final int BOARD_WIDTH = TILE_SIZE * 8;
    private static final int BOARD_HEIGHT = TILE_SIZE * 8;

    private Position selectedPos = null;
    private TreeSet<Position> legalMoves;


    public GameBoard(JLabel status) {
        // creates border around the court area, JComponent method
        setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // Enable keyboard focus on the court area. When this component has the
        // keyboard focus, key events are handled by its key listener.
        setFocusable(true);

        this.chess = new Chess();
        this.status = status;

        status.setText("White to move");

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                int px = e.getX();
                int py = e.getY();

                if (!chess.isGameOver()) {
                    handleClick(px, py);
                }


                updateStatus(); // updates the status JLabel
                repaint(); // repaints the game board
            }
        });


    }

    public void reset() {
        chess.reset();
        legalMoves = new TreeSet<Position>();
        selectedPos = null;
        status.setText("White to move");
        repaint();
        requestFocusInWindow();
    }

    public void handleClick(int px, int py) {
        int col = px / TILE_SIZE;
        int row = py / TILE_SIZE;

        if (row < 0 || row >= 8 || col < 0 || col >= 8) {
            return;
        }

        Position clicked = new Position(row, col);
        Piece clickedPiece = chess.getPieceAt(row, col);

        if (selectedPos == null) {
            // No piece is selected. Now, try to select a piece
            if (clickedPiece != null
                    && clickedPiece.getColorWhite() == chess.isWhiteToMove()) {
                selectedPos = clicked;
                //gets the legal moves that the selected piece can move to
                legalMoves = chess.getLegalMoves(row, col);
            }
        } else {
            // We already have a selected square. Attempt to move
            Position from = selectedPos;

            if (chess.makeMove(from, clicked)) {
                selectedPos = null;
                legalMoves.clear();
            } else {
                // Move was rejected. Either re-select or clear selection
                if (clickedPiece != null
                        && clickedPiece.getColorWhite() == chess.isWhiteToMove()) {
                    selectedPos = clicked;
                    legalMoves = chess.getLegalMoves(row, col);
                } else {
                    selectedPos = null;
                    legalMoves.clear();
                }
            }
        }

    }

    public void updateStatus() {
        if (!chess.isGameOver()) {
            int s = chess.getGameStatus();
            if (s == 0) {
                status.setText(chess.isWhiteToMove() ? "White to move" : "Black to move");
            } else if (s == 1) {
                status.setText(chess.isWhiteToMove() ? "White is in check" : "Black is in check");
            } else if (s == 2) {
                status.setText(chess.isWhiteToMove() ? "Checkmate! White wins. Game Over."
                        : "Checkmate! Black wins. Game Over.");
            } else if (s == 3) {
                status.setText("Draw.");
            } else {
                status.setText("Error");
            }
        } else {
            status.setText(chess.isWhiteToMove() ? "Checkmate! White wins. Game Over."
                    : "Checkmate! Black wins. Game Over.");
        }
    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw checkerboard
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean light = (row + col) % 2 == 0;
                Color squareColor = light
                        ? new Color(240, 217, 181)  // light
                        : new Color(181, 136, 99);  // dark
                g.setColor(squareColor);
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;
                g.fillRect(x, y, TILE_SIZE, TILE_SIZE);

                // Highlight selected square
                if (selectedPos != null
                        && selectedPos.row() == row
                        && selectedPos.col() == col) {
                    g.setColor(new Color(246, 246, 105, 128));
                    g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }
            }
        }



        // Draw pieces from the model
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece p = chess.getPieceAt(row, col);
                if (p != null) {
                    p.draw(g);
                }
            }
        }

        // Draw legal moves
        drawLegalMoves(g);


    }

    private void drawLegalMoves(Graphics g) {
        int radius = TILE_SIZE / 6;
        int diameter = 2 * radius;

        // semi-transparent dark circle
        g.setColor(new Color(0, 0, 0, 120));

        for (Position move : legalMoves) {
            int row = move.row();
            int col = move.col();

            int centerX = col * TILE_SIZE + TILE_SIZE / 2;
            int centerY = row * TILE_SIZE + TILE_SIZE / 2;

            int topLeftX = centerX - radius;
            int topLeftY = centerY - radius;

            g.fillOval(topLeftX, topLeftY, diameter, diameter);
        }
    }


    /**
     * Returns the size of the game board.
     */
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH, BOARD_HEIGHT);
    }
}
