package chess.player;

import java.util.Collection;

import chess.board.Board;
import chess.board.Color;
import chess.move.Move;
import chess.piece.Piece;

/**
 * Trieda reprezentuje cierneho hraca, ktory je potomkom abstraktnej triedy
 * Player.
 */
public class BlackPlayer extends Player {

    /**
     * Konštruktor pre vytvorenie BlackPlayer.
     * 
     * @param board        hracia doska
     * @param playerMoves  kolekcia ťahov hráča
     * @param oponentMoves kolekcia ťahov súpera
     */
    public BlackPlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    /**
     * @return kolekcia aktívnych ciernych figúrok
     */
    @Override
    public Collection<Piece> getActivePieces() {
        return this.getBoard().getBlackPieces();
    }

    /**
     * @return farba hráča
     */
    @Override
    public Color getColor() {
        return Color.BLACK;
    }

    /**
     * @return súper
     */
    @Override
    public Player getOponent() {
        return this.getBoard().getOpponentPlayer(this.getColor());
    }
}
