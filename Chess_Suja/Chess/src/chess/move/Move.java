package chess.move;

import chess.board.Board;
import chess.board.Game;
import chess.piece.King;
import chess.piece.Piece;
import chess.piece.Rook;

/**
 * Trieda reprezentuje ťah v šachovej hre.
 */
public class Move {
    private final Board board;
    private final Piece movingPiece;
    private final Piece takenPiece;
    private final Piece newPiece;
    private final int finalPosition;
    private boolean castle = false;
    private Rook oldRook;

    /**
     * Konštruktor pre vytvorenie noveho tahu.
     *
     * @param board         šachovnica
     * @param movingPiece   pohybujúca sa figurka
     * @param finalPosition konečná pozícia
     * @param takenPiece    figurka, ktorý bol odobratý
     * @param newPiece      nový figurka po promote
     */
    public Move(final Board board, final Piece movingPiece, final int finalPosition, final Piece takenPiece,
            final Piece newPiece) {
        this.board = board;
        this.movingPiece = movingPiece;
        this.finalPosition = finalPosition;
        this.takenPiece = takenPiece;
        this.newPiece = newPiece;
    }

    public Move(final Board board, final King movingPiece, final int finalPosition, final Rook rook,
            final boolean castle, final Rook oldRook) {
        this.board = board;
        this.movingPiece = movingPiece;
        this.finalPosition = finalPosition;
        this.takenPiece = null;
        this.newPiece = rook;
        this.castle = castle;
        this.oldRook = oldRook;
    }

    /**
     * @return konečná pozícia
     */
    public int getFinalPosition() {
        return this.finalPosition;
    }

    /**
     * @return pohybujúcu sa figurku
     */
    public Piece getMovedPiece() {
        return this.movingPiece;
    }

    /**
     * @return pozícia pohybujúcej sa figurky
     */
    public int getPossOfMovedPiece() {
        return this.movingPiece.getPosition();
    }

    /**
     * @return nová šachovnica po vykonaní ťahu
     */
    public Board execute() {
        final Game game = new Game();
        game.setCurrentPlayer(this.board.getCurrentPlayer().getOponent().getColor());
        if (this.takenPiece != null) {
            for (final Piece piece : this.board.getAllActivePieces()) {
                if (this.takenPiece.equals(piece)) {
                    game.removePiece(this.takenPiece);
                }
            }
        }
        for (final Piece piece : this.board.getAllActivePieces()) {
            if (this.movingPiece.equals(piece)) {
                game.setPiece(piece.movePiece(this));
            } else if (!piece.equals(this.takenPiece)) {
                game.setPiece(piece);
            }
        }
        if (this.newPiece != null) {
            game.removePiece(this.movingPiece);
            game.setPiece(this.newPiece);
        }
        if (this.castle) {
            game.removePiece(this.oldRook);
        }
        this.castle = false;

        return game.setGame();

    }

}
