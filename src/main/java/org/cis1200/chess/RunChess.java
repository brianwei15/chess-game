package org.cis1200.chess;

import java.awt.*;
import javax.swing.*;


public class RunChess implements Runnable {
    public void run() {

        // Top-level frame in which game components live
        final JFrame frame = new JFrame("Chess");
        frame.setLocation(300, 300);

        // Status panel
        final JPanel status_panel = new JPanel();
        frame.add(status_panel, BorderLayout.SOUTH);
        final JLabel status = new JLabel("Setting up...");
        status_panel.add(status);

        // Game board
        final GameBoard board = new GameBoard(status);
        frame.add(board, BorderLayout.CENTER);

        // Reset button
        final JPanel control_panel = new JPanel();
        frame.add(control_panel, BorderLayout.NORTH);

        // Note here that when we add an action listener to the reset button, we
        // define it as an anonymous inner class that is an instance of
        // ActionListener with its actionPerformed() method overridden. When the
        // button is pressed, actionPerformed() will be called.
        final JButton reset = new JButton("Reset");
        reset.addActionListener(e -> board.reset());
        control_panel.add(reset);

        // Instructions button
        final JButton instructions = new JButton("Instructions");
        instructions.addActionListener(e -> {
            showInstructions(frame);
        });
        control_panel.add(instructions);

        // Put the frame on the screen
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Start the game
        board.reset();
    }

    private void showInstructions(JFrame frame) {
        String message =
                "Chess – How to Play\n\n" +
                        "Goal:\n" +
                        "- Checkmate your opponent's king (put it in check so it cannot escape)." +
                        "\n\n" +
                        "Controls:\n" +
                        "- Click on one of your pieces to select it.\n" +
                        "- Legal moves for that piece are shown as small circles on the board.\n" +
                        "- Click on a highlighted square to move there.\n" +
                        "- Use the 'Reset' button at the top to start a new game.\n\n" +
                        "Rules & Features Implemented:\n" +
                        "- Full check logic:\n" +
                        "  • Straightforward checks are detected.\n" +
                        "  • The king cannot move into check.\n" +
                        "  • You cannot move a piece if it leaves your own king in check.\n" +
                        "  • When in check, only moves that resolve the check are allowed (move " +
                        "king, capture, or block).\n" +
                        "- Checkmate:\n" +
                        "  • Checkmate is detected and announced.\n" +
                        "  • The game ends when a player is checkmated.\n" +
                        "- Castling:\n" +
                        "  • Allowed only if neither the king nor the rook has moved.\n" +
                        "  • Supported on both king side and queen side.\n" +
                        "- En passant:\n" +
                        "  • Supported when a pawn moves two squares and could have been " +
                        "captured on the intermediate square.\n" +
                        "  • The en passant capture is only valid on the very next move.\n\n" +
                        "Have fun!";

        JOptionPane.showMessageDialog(
                frame,
                message,
                "How to Play Chess",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
