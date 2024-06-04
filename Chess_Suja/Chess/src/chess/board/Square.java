package chess.board;

import chess.piece.Piece;

/**
 * Trieda reprezentuje policko na šachovnici.
 */
public class Square {
    private final int position;
    private Piece piece;

    /**
     * Konštruktor pre vytvorenie policka na šachovnici.
     * 
     * @param position pozícia políčka
     * @param piece    kúsok na šachovnici
     */
    public Square(final int position, final Piece piece) {
        this.position = position;
        this.piece = piece;
    }

    /**
     * Nastaví kúsok na šachovnici.
     * 
     * @param piece na šachovnici
     */
    public void setPiece(final Piece piece) {
        this.piece = piece;
    }

    /**
     * @return true, ak je štvorec voľný, inak false
     */
    public boolean isFree() {
        return this.piece == null;
    }

    /**
     * @return pozícia políčka
     */
    public int getPosition() {
        return this.position;
    }

    /**
     * @return kúsok na šachovnici
     */
    public Piece getPiece() {
        return this.piece;
    }
}