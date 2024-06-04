package chess.board;

import java.util.HashMap;
import java.util.Map;

import chess.piece.Piece;

/**
 * Pomocna trieda pre vytvaranie dosky.
 * Udrziava aktualne pozicie figurok a aktualneho hraca.
 */
public class Game {

    private final Map<Integer, Piece> pieceLayout;
    private Color currentPlayer;

    /**
     * Vytvára novú inštanciu hry.
     */
    public Game() {
        this.pieceLayout = new HashMap<>();
    }

    /**
     * Nastavuje figúrku na šachovnicu.
     * 
     * @param piece figúrka, ktorá sa má nastaviť
     * @return aktualizovaná inštancia hry
     */
    public Game setPiece(final Piece piece) {
        this.pieceLayout.put(piece.getPosition(), piece);
        return this;
    }

    /**
     * @return nová inštancia šachovnice
     */
    public Board setGame() {
        return new Board(this);
    }

    /**
     * Odstraňuje figúrky zo šachovnice.
     * 
     * @param piece figúra, ktorá sa má odstrániť
     * @return aktualizovaná inštancia hry
     */
    public void removePiece(final Piece piece) {
        this.pieceLayout.remove(piece.getPosition());
    }

    /**
     * Nastavuje aktuálneho hráča.
     * 
     * @param color farba aktuálneho hráča
     * @return aktualizovaná inštancia hry
     */
    public Game setCurrentPlayer(final Color color) {
        this.currentPlayer = color;
        return this;
    }

    /**
     * @return mapa s umiestnením figuriek
     */
    public Map<Integer, Piece> getPiece() {
        return this.pieceLayout;
    }

    /**
     * @return aktuálny hráč
     */
    public Color getCurrentPlayer() {
        return this.currentPlayer;
    }

}
