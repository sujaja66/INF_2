package chess.player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.move.Move;
import chess.piece.King;
import chess.piece.Piece;
import chess.piece.PieceType;

/**
 * Abstraktná trieda reprezentujúca hráča v šachovej hre.
 */
public abstract class Player {

    /**
     * Metóda pre výpočet útokov na dané políčko.
     * 
     * @param position     pozícia políčka
     * @param oponentMoves kolekcia možných ťahov súpera
     * @return kolekcia útokov na políčko
     */
    protected static Collection<Move> calculateAttacksOnTile(final int position, final Collection<Move> oponentMoves) {
        final List<Move> moves = new ArrayList<>();
        for (final Move move : oponentMoves) {
            if (position == move.getFinalPosition()) {
                moves.add(move);
            }
        }
        return moves;
    }

    private final Board board;
    private final King king;
    private final Collection<Move> moves = new ArrayList<>();
    private final boolean isInCheck;

    /**
     * Konštruktor pre hráča.
     * 
     * @param board        šachovnica
     * @param moves        kolekcia možných ťahov hráča
     * @param oponentMoves kolekcia možných ťahov súpera
     */
    Player(final Board board, final Collection<Move> moves, final Collection<Move> oponentMoves) {
        this.board = board;
        this.king = this.getKing();
        this.moves.addAll(moves);
        this.isInCheck = !Player.calculateAttacksOnTile(this.king.getPosition(), oponentMoves).isEmpty();
    }

    /**
     * Metóda pre získanie kráľa hráča.
     * 
     * @return kráľ hráča
     * @throws RuntimeException ak sa kráľ nenájde
     */
    public King getKing() {
        for (final Piece piece : this.getActivePieces()) {
            if (piece.getPieceType() == PieceType.KING) {
                return (King)piece;
            }
        }
        throw new RuntimeException("how did u do that???!!!!");
    }

    /**
     * Metóda pre zistenie, či je hráč v checku.
     * 
     * @return true, ak je hráč v checku, inak false
     */
    public boolean isCheck() {
        return this.isInCheck;
    }

    /**
     * Metóda pre zistenie, či je hráč v mate
     * 
     * @return true, ak je hráč v mate, inak false
     */
    public boolean isChesckMate() {
        return this.isInCheck && !this.hasMoves();
    }

    /**
     * Metóda pre zistenie, či je hráč v pate
     * 
     * @return true, ak je hráč v pate, inak false
     */
    public boolean isStaleMate() {
        return !this.isInCheck && !this.hasMoves();
    }

    /**
     * @return mozne tahy hráča
     */
    public Collection<Move> getMoves() {
        return this.moves;
    }

    /**
     * @return aktívne figúrky hráča
     */
    public abstract Collection<Piece> getActivePieces();

    /**
     * Abstraktná metóda
     * 
     * @return farba hráča
     */
    public abstract Color getColor();

    /**
     * Abstraktná metóda
     * 
     * @return súper
     */
    public abstract Player getOponent();

    /**
     * Metóda pre zistenie, či hráč má ešte nejaké ťahy.
     * 
     * @return true, ak hráč má ešte ťahy, inak false
     */
    private boolean hasMoves() {
        for (final Move move : this.moves) {
            if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                return true;
            }
        }
        return false;
    }

    protected Board getBoard() {
        return this.board;
    }
}
