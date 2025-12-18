=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=
CIS 1200 Game Project README
PennKey: 21620662
=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=

===================
=: Core Concepts :=
===================

- List the four core concepts, the features they implement, and why each feature
  is an appropriate use of the concept. Incorporate the feedback you got after
  submitting your proposal.

  1. 2D Array. I used an 8x8 2d array of pieces to represent the chess board. This
  is an appropriate use of this concept because it satisfies the requirements of
  the 2d array concept and is a great way to store the state of the board. I represent
  empty squares with null pieces and filled squares with a subclass of Piece for the
  corresponding piece.

  2. Collections. I use a TreeSet to store the legal moves of each piece. These moves
  should not be duplicate and do not need to be ordered, so a treeset is a good
  data structure to use for this implementation. In addition, the set resizes during
  game execution because when a piece moves, its legal moves change.

  3. Inheritance and Subtyping. I have a super class Piece and subclasses for the 7
  different chess pieces. I use inheritance and subtyping because each piece has
  different legal moves, so I abstract the getlegalMoves method for each piece. The
  other information like position (row, col), color, and more are just stored in
  the Piece class because they do not differ between piece types.

  4. Complex Game Logic. I have implemented all the required complex game logic for
  chess: Checks, checkmates, castling, and en passant.

===============================
=: File Structure Screenshot :=
===============================
- Include a screenshot of your project's file structure. This should include
  all of the files in your project, and the folders they are in. You can
  upload this screenshot in your homework submission to gradescope, named 
  "file_structure.png".

=========================
=: Your Implementation :=
=========================

- Provide an overview of each of the classes in your code, and what their
  function is in the overall game.

  RunChess:
  - sets up the frame and widgets for the GUI

  GameBoard:
  - sets up the chessboard and allows the user to interact with the board
  - determines top level logic of clicking (selecting a square with a piece,
  selecting an empty square, and when the user is selecting a square to move to
  - once click position is determined, it is passed to the Chess Class

  Chess:
  - does all the logic and manipulation of pieces for the game of Chess.
  - Represents the board as a 2d array of Piece objects.

  Piece:
  - an abstract class that has subclasses for each piece type: Bishop, King, Knight,
  Pawn, Queen, Rook.
  - stores the row, column, color, if a piece has moved, and the candidateMoves of a piece
  - abstracts the getLegalMoves method for each subclass to take care of (because each
  type of piece has a different movement capability

  Bishop, King, Knight, Pawn, Queen, Rook
  - Subclasses of Piece
  - Contains individualized logic for getting the legal moves of each piece type
  because each piece moves differently.
  - Draws its own image


- Were there any significant stumbling blocks while you were implementing your
  game (related to your design, or otherwise)?

  The most significant stumbling block was implementing the logic for checking. It took a
  long time to think of a good implementation.
  In addition, castling was pretty difficult. I had to think of a lot of conditionals that
  would make it possible.

- Evaluate your design. Is there a good separation of functionality? How well is
  private state encapsulated? What would you refactor, if given the chance?

  I think there is pretty good separation of functionality because the Chess game completely
  controls the backend game state and the Pieces are abstracted well. I think the private
  state is encapsulated pretty well. All of my important instance variables are private and
  include getters/setters if necessary. I think I would maybe refactor the way I do position.
  I thought making a Position Record would be a good idea, but every time I need to declare a
  position, I have to do 'new Position(row, col)', which is lengthy and annoying.



========================
=: External Resources :=
========================

- Cite any external resources (images, tutorials, etc.) that you may have used 
  while implementing your game.

  Lecture Slides, starter code, java swing documentation
  Chess Piece Images: https://github.com/lichess-org/lila/issues/3411

