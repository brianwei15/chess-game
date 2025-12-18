package org.cis1200.chess;

import org.junit.jupiter.api.*;
import java.awt.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChessTest {
    Chess t;

    @BeforeEach
    public void setUp() {
        t = new Chess();
    }

    @Test
    public void testResetConditions() {
        t.reset();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (row < 2 || row >= 6) {
                    assertTrue(t.getPieceAt(row, col) != null);
                } else {
                    assertTrue(t.getPieceAt(row, col) == null);
                }
            }
        }

        assertFalse(t.isGameOver());
        assertTrue(t.isWhiteToMove());
        assertEquals(0, t.checkWinner());

    }

    @Test
    public void foolsMateTest() {
        //White Pawn e4
        assertTrue(t.isWhiteToMove());
        assertFalse(t.isGameOver());
        t.makeMove(new Position(6, 4), new Position(4, 4));

        //Black Pawn f6
        assertFalse(t.isWhiteToMove());
        assertFalse(t.isGameOver());
        t.makeMove(new Position(1, 5), new Position(2, 5));

        //White Pawn f4
        assertTrue(t.isWhiteToMove());
        assertFalse(t.isGameOver());
        t.makeMove(new Position(6, 5), new Position(4, 5));

        //Black Pawn g5
        assertFalse(t.isWhiteToMove());
        assertFalse(t.isGameOver());
        t.makeMove(new Position(1, 6), new Position(3, 6));

        //White Queen h5
        assertTrue(t.isWhiteToMove());
        assertFalse(t.isGameOver());
        t.makeMove(new Position(7, 3), new Position(3, 7));

        //now black should be in checkmate
        assertTrue(t.isGameOver());

    }

    @Test
    public void testPieceMovementsAndCastling() {
        //White Pawn e4
        t.makeMove(new Position(6, 4), new Position(4, 4));
        assertTrue(t.getPieceAt(4, 4) instanceof Pawn);

        //Black Pawn e5
        t.makeMove(new Position(1, 4), new Position(3, 4));
        assertTrue(t.getPieceAt(3, 4) instanceof Pawn);

        //White Knight f3
        t.makeMove(new Position(7, 6), new Position(5, 5));
        assertTrue(t.getPieceAt(5, 5) instanceof Knight);

        //Black Knight f6
        t.makeMove(new Position(0, 6), new Position(2, 5));
        assertTrue(t.getPieceAt(2, 5) instanceof Knight);

        //White Bishop c4
        t.makeMove(new Position(7, 5), new Position(4, 2));
        assertTrue(t.getPieceAt(4, 2) instanceof Bishop);

        //Black Bishop c5
        t.makeMove(new Position(0, 5), new Position(3, 2));
        assertTrue(t.getPieceAt(3, 2) instanceof Bishop);

        //White Queen e2
        t.makeMove(new Position(7, 3), new Position(6, 4));
        assertTrue(t.getPieceAt(6, 4) instanceof Queen);

        //Black Queen e6
        t.makeMove(new Position(0, 3), new Position(1, 4));
        assertTrue(t.getPieceAt(1, 4) instanceof Queen);

        //White CASTLE RIGHT
        t.makeMove(new Position(7, 4), new Position(7, 6));
        assertTrue(t.getPieceAt(7, 6) instanceof King);
        assertTrue(t.getPieceAt(7, 5) instanceof Rook);

        //Black CASTLE RIGHT
        t.makeMove(new Position(0, 4), new Position(0, 6));
        assertTrue(t.getPieceAt(0, 6) instanceof King);
        assertTrue(t.getPieceAt(0, 5) instanceof Rook);

        //White king h8
        t.makeMove(new Position(7, 6), new Position(7, 7));
        assertTrue(t.getPieceAt(7, 7) instanceof King);

        //Black king a8
        t.makeMove(new Position(0, 6), new Position(0, 7));
        assertTrue(t.getPieceAt(0, 7) instanceof King);




    }
}
