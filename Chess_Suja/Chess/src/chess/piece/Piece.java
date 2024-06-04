package chess.piece;

import java.util.Collection;

import chess.board.Board;
import chess.board.Color;
import chess.move.Move;

/**
 * Abstraktná trieda reprezentujúca šachovú figúru.
 */
public abstract class Piece {
    private PieceType pieceType;
    private int position;
    private Color color;

    /**
     * Konštruktor pre vytvorenie novej šachovej figúry.
     * 
     * @param pieceType typ figúry
     * @param position  pozícia figúry na šachovnici
     * @param color     farba figúry
     */
    public Piece(final PieceType pieceType, final int position, final Color color) {
        this.color = color;
        this.position = position;
        this.pieceType = pieceType;
    }

    /**
     * @return pozícia figúry
     */
    public int getPosition() {
        return this.position;
    }

    /**
     * @return farba figúry
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * @return typ figúry
     */
    public PieceType getPieceType() {
        return this.pieceType;
    }

    /**
     * Abstraktná metóda
     * 
     * @param board šachovnica
     * @return kolekcia možných ťahov figúry
     */
    public abstract Collection<Move> getMoves(Board board);

    /**
     * Abstraktná metóda
     * 
     * @param move ťah, ktorý sa má vykonať
     * @return nová figúra po vykonaní ťahu
     */
    public abstract Piece movePiece(Move move);

    /**
     * Abstraktná metóda
     * 
     * @return reprezentácia figúry vo forme reťazca
     */
    public abstract String toString();
}
