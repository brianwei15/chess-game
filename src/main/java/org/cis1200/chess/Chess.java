package org.cis1200.chess;


import java.util.TreeSet;

public class Chess {
    private Piece[][] board;
    private boolean whiteToMove;
    private boolean gameOver;

    private int gameStatus;

    private TreeSet<Position> legalMoves;

    private TreeSet<Position> attackedByOpp;

    private Position posOfLastPawnPush;


    /**
     * Constructor sets up game state.
     */
    public Chess() {
        reset();
    }

    /**
     *
     * @param from position to move from
     * @param to position to move to
     * @return whether the turn was successful
     */
    public boolean makeMove(Position from, Position to) {
        if (gameOver) {
            System.out.println("GAME OVER");
            return false;
        }

        int fromRow = from.row();
        int fromCol = from.col();
        int toRow = to.row();
        int toCol = to.col();

        //Check if in bounds
        if (fromRow < 0 || fromRow >= 8 || fromCol < 0 || fromCol >= 8
                || toRow < 0 || toRow >= 8 || toCol < 0) {
            return false;
        }

        Piece p = board[fromRow][fromCol];

        //check if p is a valid piece
        if (p == null || p.getColorWhite() != whiteToMove) {
            return false;
        }

        //updates the attacked squares. Used for check detection
        updateAttackedSquares();

        legalMoves = getLegalMoves(fromRow, fromCol);

        if (legalMoves.contains(to)) {

            //move the first piece
            board[toRow][toCol] = p;

            //castling logic
            if (p instanceof King && fromRow == toRow && Math.abs(toCol - fromCol) == 2) {
                if (toCol - fromCol == 2) {
                    Piece rook = board[fromRow][7];
                    board[fromRow][5] = rook;
                    rook.setCol(5);
                    rook.setMoved();
                    board[fromRow][7] = null;
                } else if (toCol - fromCol == -2) {
                    Piece rook = board[fromRow][0];
                    board[fromRow][3] = rook;
                    rook.setCol(3);
                    rook.setMoved();
                    board[fromRow][0] = null;
                }
            }

            //en passant update

            if (p instanceof Pawn && Math.abs(fromCol - toCol) == 1
                    && posOfLastPawnPush != null
                    && posOfLastPawnPush.col() == toCol
                    && (fromRow == 3 || fromRow == 4)) {
                //now we know that the move must be an en passant move
                // case it by color, and then by en passant direction
                board[fromRow][toCol] = null;
            }

            //en passant update posOfLastPawnPush logic
            if (p instanceof Pawn && Math.abs(fromRow - toRow) == 2) {
                //basically, if this move is a pawn jump of 2 tiles, then set
                posOfLastPawnPush = new Position(toRow, toCol);
            } else {
                posOfLastPawnPush = null;
            }
            board[fromRow][fromCol] = null;
            p.setRow(toRow);
            p.setCol(toCol);

            p.setMoved();
            flipWhiteToMove();


            gameStatus = checkWinner();

            return true;
        } else {
            return false;
        }
    }

    /**
     * checkWinner checks whether the game has reached a win condition.
     *
     * @return 0 if nobody has won yet, 1 if current player is in check,
     * 2 if player is in checkmate, 3 if stalemate, and 0 otherwise
     */
    public int checkWinner() {
        updateAttackedSquares();
        boolean inCheck = kingIsInCheck();
        if (inCheck && noLegalMoves()) {
            //checkmate condition
            gameOver = true;
            return 2;
        } else if (inCheck) {
            //condition for regular check
            return 1;
        } else if (noLegalMoves()) {
            //condition for stalemate
            return 3;
        } else {
            return 0;
        }
    }

    //outputs true if a piece has no legal moves. Used for checkmate
    private boolean noLegalMoves() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                if (p != null && p.getColorWhite() == isWhiteToMove()
                        && !getLegalMoves(r, c).isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * printGameState prints the current game state
     * for debugging.
     */
    public void printGameState() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] != null) {
                    System.out.print(board[i][j].getLetter());
                } else {
                    System.out.print(" ");
                }
                if (j < 7) {
                    System.out.print(" | ");
                }
            }
            System.out.print("\n");
        }
        System.out.print("\n");
    }

    /**
     * reset (re-)sets the game state to start a new game.
     */
    public void reset() {
        board = new Piece[8][8];
        whiteToMove = true;
        gameOver = false;
        legalMoves = new TreeSet<Position>();
        attackedByOpp = new TreeSet<Position>();
        gameStatus = 0;
        //game status of 0 means that everything is all good.
        //game status of 1 means that the current player is in check.
        //game status of 2 means that the current player is in checkmate
        posOfLastPawnPush = null;
        //this variable is 0 if the previous move was not a pawn push of 2 tiles,
        //and is the column number if the previous move was a pawn push of 2 tiles.

        //fresh black pieces
        board[1][0] = new Pawn(1, 0, false);
        board[1][1] = new Pawn(1, 1, false);
        board[1][2] = new Pawn(1, 2, false);
        board[1][3] = new Pawn(1, 3, false);
        board[1][4] = new Pawn(1, 4, false);
        board[1][5] = new Pawn(1, 5, false);
        board[1][6] = new Pawn(1, 6, false);
        board[1][7] = new Pawn(1, 7, false);

        board[0][0] = new Rook(0, 0, false);
        board[0][1] = new Knight(0, 1, false);
        board[0][2] = new Bishop(0,2, false);
        board[0][3] = new Queen(0,3,false);
        board[0][4] = new King(0, 4, false);
        board[0][5] = new Bishop(0,5, false);
        board[0][6] = new Knight(0, 6, false);
        board[0][7] = new Rook(0, 7, false);



        //fresh white pieces
        board[6][0] = new Pawn(6, 0, true);
        board[6][1] = new Pawn(6, 1, true);
        board[6][2] = new Pawn(6, 2, true);
        board[6][3] = new Pawn(6, 3, true);
        board[6][4] = new Pawn(6, 4, true);
        board[6][5] = new Pawn(6, 5, true);
        board[6][6] = new Pawn(6, 6, true);
        board[6][7] = new Pawn(6, 7, true);

        board[7][0] = new Rook(7, 0, true);
        board[7][1] = new Knight(7,1, true);
        board[7][2] = new Bishop(7,2, true);
        board[7][3] = new Queen(7, 3, true);
        board[7][4] = new King(7, 4, true);
        board[7][5] = new Bishop(7,5, true);
        board[7][6] = new Knight(7, 6, true);
        board[7][7] = new Rook(7, 7, true);
    }


    public boolean isWhiteToMove() {
        return whiteToMove;
    }

    public void flipWhiteToMove() {
        whiteToMove = !whiteToMove;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getGameStatus() {
        return gameStatus;
    }

    public Piece getPieceAt(int r, int c) {
        if (c >= 0 && c < board.length && r >= 0 && r < board.length) {
            return board[r][c];
        } else {
            return null;
        }
    }

    //filters the legal moves given by individual pieces to include squares affected by checks
    public TreeSet<Position> getLegalMoves(int row, int col) {
        TreeSet<Position> potentialMoves = board[row][col].getLegalMoves(board);
        TreeSet<Position> filteredMoves = new TreeSet<Position>();

        for (Position potential : potentialMoves) {
            //simulate if this move will result in the king being in check
            int targetRow = potential.row();
            int targetCol = potential.col();
            Piece target = board[targetRow][targetCol];
            Piece current = board[row][col];


            //move current piece to position of target
            board[targetRow][targetCol] = current;
            current.setRow(targetRow);
            current.setCol(targetCol);

            //old position of current piece is null
            board[row][col] = null;

            //updates the attacked squares. Used for check detection
            updateAttackedSquares();

            //If king is not in check, then include the move.
            if (!kingIsInCheck()) {
                filteredMoves.add(potential);
            }

            //revert state of board to undo the simulated move.
            board[targetRow][targetCol] = target;

            //update the target piece position
            board[row][col] = current;
            current.setRow(row);
            current.setCol(col);
        }

        //CASTLING LOGIC
        if (board[row][col] instanceof King) {
            if (canCastleRight()) {
                filteredMoves.add(new Position(row, 6));
            } else if (canCastleLeft()) {
                filteredMoves.add(new Position(row, 2));
            }
        }
        if (board[row][col] instanceof Pawn) {
            if (canEnPassantLeft(row, col)) {
                if (isWhiteToMove()) {
                    filteredMoves.add(new Position(row - 1, col - 1));
                } else {
                    filteredMoves.add(new Position(row + 1, col - 1));
                }
            }
            if (canEnPassantRight(row, col)) {
                if (isWhiteToMove()) {
                    filteredMoves.add(new Position(row - 1, col + 1));
                } else {
                    filteredMoves.add(new Position(row + 1, col + 1));
                }
            }
        }
        return filteredMoves;
    }

    //updates the squares that white is "attacking" and black is "attacking"
    private void updateAttackedSquares() {
        attackedByOpp.clear();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                //adds a square to the set if an opposing piece is attacking it
                if (p != null && p.getColorWhite() != isWhiteToMove()) {
                    attackedByOpp.addAll(p.getAttackedSquares(board));
                }
            }
        }
    }

    //returns the position of the king of whoever's turn it is
    private Position kingPos() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] instanceof King && board[r][c].getColorWhite() == whiteToMove) {
                    return new Position(r, c);
                }
            }
        }
        //should never return null because there will always be a king on the board.
        return null;
    }

    private boolean kingIsInCheck() {
        Position kingPos = kingPos();

        //possibly consider returning the pieces that are attacking the king,
        //or the escape squares for the king and the squares that can be used to block.
        return attackedByOpp.contains(kingPos);
    }

    private boolean canCastleRight() {

        int row;
        if (isWhiteToMove()) {
            row = 7;
        } else {
            row = 0;
        }

        //checking if king and rook are valid
        Piece king = board[row][4];
        if (king == null || !(king instanceof King) || king.getHasMoved()) {
            return false;
        }
        Piece rook = board[row][7];
        if (rook == null || !(rook instanceof Rook) || rook.getHasMoved()) {
            return false;
        }

        //check if squares between are empty
        if (board[row][5] != null || board[row][6] != null) {
            return false;
        }


        //check if any of the squares are being attacked
        if (attackedByOpp.contains(new Position(row, 4)) ||
                attackedByOpp.contains(new Position(row, 5)) ||
                attackedByOpp.contains(new Position(row, 6)) ||
                attackedByOpp.contains(new Position(row, 7))) {
            return false;
        }

        return true;

    }

    private boolean canCastleLeft() {

        int row;
        if (isWhiteToMove()) {
            row = 7;
        } else {
            row = 0;
        }

        //checking if king and rook are valid
        Piece king = board[row][4];
        if (king == null || !(king instanceof King) || king.getHasMoved()) {
            return false;
        }
        Piece rook = board[row][0];
        if (rook == null || !(rook instanceof Rook) || rook.getHasMoved()) {
            return false;
        }

        //check if squares between are empty
        if (board[row][1] != null || board[row][2] != null || board[row][3] != null) {
            return false;
        }


        //check if any of the squares are being attacked
        if (attackedByOpp.contains(new Position(row, 0)) ||
                attackedByOpp.contains(new Position(row, 1)) ||
                attackedByOpp.contains(new Position(row, 2)) ||
                attackedByOpp.contains(new Position(row, 3)) ||
                attackedByOpp.contains(new Position(row, 4))) {
            return false;
        }

        return true;

    }

    private boolean canEnPassantLeft(int r, int c) {
        int targetRow;
        int targetCol;
        Position targetPawn = posOfLastPawnPush;
        if (targetPawn == null) {
            return false;
        } else {
            targetRow = targetPawn.row();
            targetCol = targetPawn.col();
        }
        if (r == targetRow && c == targetCol + 1) {
            return true;
        }
        return false;
    }

    private boolean canEnPassantRight(int r, int c) {
        int targetRow;
        int targetCol;
        Position targetPawn = posOfLastPawnPush;
        if (targetPawn == null) {
            return false;
        } else {
            targetRow =  targetPawn.row();
            targetCol = targetPawn.col();
        }
        if (r == targetRow && c == targetCol - 1) {
            return true;
        }
        return false;
    }
    /**
     * This main method illustrates how the model is completely independent of
     * the view and controller. We can play the game from start to finish
     * without ever creating a Java Swing object.
     *
     * This is modularity in action, and modularity is the bedrock of the
     * Model-View-Controller design framework.
     *
     * Run this file to see the output of this method in your console.
     */
    public static void main(String[] args) {
        System.out.println("Welcome to Chess!");

        Chess t = new Chess();
        t.printGameState();

        //White Pawn e4
        t.makeMove(new Position(6, 4), new Position(4, 4));
        t.printGameState();

        //Black Pawn f6
        t.makeMove(new Position(1, 5), new Position(2, 5));
        t.printGameState();

        //White Pawn f4
        t.makeMove(new Position(6, 5), new Position(4, 5));
        t.printGameState();

        //Black Pawn g5
        t.makeMove(new Position(1, 6), new Position(3, 6));
        t.printGameState();

        //White Queen h5
        t.makeMove(new Position(7, 3), new Position(3, 7));
        t.printGameState();
    }
}
