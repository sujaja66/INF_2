package chess.player;

import java.util.Collection;

import chess.board.Board;
import chess.board.Color;
import chess.move.Move;
import chess.piece.Piece;

/**
 * Trieda reprezentuje bieleho hraca, ktory je potomkom abstraktnej triedy
 * Player.
 */
public class WhitePlayer extends Player {

    /**
     * Konštruktor pre vytvorenie WhitePlayer.
     * 
     * @param board        hracia doska
     * @param playerMoves  kolekcia ťahov hráča
     * @param oponentMoves kolekcia ťahov súpera
     */
    public WhitePlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    /**
     * @return kolekcia aktívnych bielych figúrok
     */
    @Override
    public Collection<Piece> getActivePieces() {
        return this.getBoard().getWhitePieces();
    }

    /**
     * @return farba hráča
     */
    @Override
    public Color getColor() {
        return Color.WHITE;
    }

    /**
     * @return súper
     */
    @Override
    public Player getOponent() {
        return this.getBoard().getOpponentPlayer(this.getColor());
    }
}
