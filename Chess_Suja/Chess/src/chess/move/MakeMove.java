package chess.move;

import chess.board.Board;

/**
 * Trieda MakeMove reprezentuje vykonanie ťahu v šachovej hre.
 */
public class MakeMove {

    private final Board newBoard;
    private final Move move;
    private final boolean legalMove;

    /**
     * Konštruktor pre vytvorenie objektu MakeMove.
     * 
     * @param board     šachovnica pred vykonaním ťahu
     * @param move      ťah, ktorý sa má vykonať
     * @param legalMove pravdivostná hodnota, či je ťah legálny
     */
    public MakeMove(final Board board, final Move move, final boolean legalMove) {
        this.newBoard = board;
        this.move = move;
        this.legalMove = legalMove;
    }

    /**
     * Metóda pre vytvorenie ťahu na základe aktuálnej šachovnice, počiatočnej a
     * konečnej pozície.
     * 
     * @param board           aktuálna šachovnica
     * @param currentPosition počiatočná pozícia
     * @param finalPosition   konečná pozícia
     * @return vytvorený ťah
     */
    public static Move createMove(final Board board, final int currentPosition, final int finalPosition) {
        for (final Move move : board.getAllMoves()) {
            if (move.getPossOfMovedPiece() == currentPosition && move.getFinalPosition() == finalPosition) {
                return move;
            }
        }
        return null;
    }

    /**
     * @return pravdivostná hodnota, či je ťah legálny
     */
    public boolean getIfIsLegal() {
        return this.legalMove;
    }

    /**
     * @return šachovnicu po vykonaní ťahu
     */
    public Board getBoard() {
        return this.newBoard;
    }

    /**
     * @return ťah, ktorý sa má vykonať
     */
    public Move getMove() {
        return this.move;
    }

}
