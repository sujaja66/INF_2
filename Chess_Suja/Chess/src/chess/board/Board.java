package chess.board;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.move.MakeMove;
import chess.move.Move;
import chess.piece.Bishop;
import chess.piece.King;
import chess.piece.Knight;
import chess.piece.Pawn;
import chess.piece.Piece;
import chess.piece.Queen;
import chess.piece.Rook;
import chess.player.BlackPlayer;
import chess.player.Player;
import chess.player.WhitePlayer;

/**
 * Reprezentuje šachovú dosku.
 */
public class Board {

    private final List<Square> board;
    private final Collection<Piece> whitePieces;
    private final Collection<Piece> blackPieces;
    private final WhitePlayer whitePlayer;
    private final BlackPlayer blackPlayer;
    private final Collection<Move> whiteMoves;
    private final Collection<Move> blackMoves;

    private final Player currentPlayer;

    /**
     * vytvorí novú šachovú dosku, priradi hráčov a figúrky a vypočíta určí hráča na
     * ťahu
     *
     * @param game Objekt ktorý obsahuje informácie o rozpoložení hry, a aktuálneho
     *             hráča
     */
    public Board(final Game game) {
        this.board = this.newBoard(game);
        this.whitePieces = this.getAllActivePieces(this.board, Color.WHITE);
        this.blackPieces = this.getAllActivePieces(this.board, Color.BLACK);
        this.whiteMoves = this.getMoves(this.whitePieces);
        this.blackMoves = this.getMoves(this.blackPieces);
        this.whitePlayer = new WhitePlayer(this, this.whiteMoves, this.blackMoves);
        this.blackPlayer = new BlackPlayer(this, this.blackMoves, this.whiteMoves);
        this.currentPlayer = game.getCurrentPlayer().choosePlayer(this.whitePlayer, this.blackPlayer);
    }

    /**
     * Staticka metoda
     *
     * @return vytvori novu sachovu dosku a priradi hracov a figúrky v pociatocnej
     *         pozicii
     */
    public static Board startingPosition() {
        final Game newGame = new Game();
        newGame.setPiece(new Rook(Color.BLACK, 0, false));
        newGame.setPiece(new Knight(Color.BLACK, 1));
        newGame.setPiece(new Bishop(Color.BLACK, 2));
        newGame.setPiece(new Queen(Color.BLACK, 3));
        newGame.setPiece(new King(Color.BLACK, 4, false));
        newGame.setPiece(new Bishop(Color.BLACK, 5));
        newGame.setPiece(new Knight(Color.BLACK, 6));
        newGame.setPiece(new Rook(Color.BLACK, 7, false));
        for (int i = 0; i < 8; i++) {
            newGame.setPiece(new Pawn(Color.BLACK, (8 + i)));
        }

        newGame.setPiece(new Rook(Color.WHITE, 56, false));
        newGame.setPiece(new Knight(Color.WHITE, 57));
        newGame.setPiece(new Bishop(Color.WHITE, 58));
        newGame.setPiece(new Queen(Color.WHITE, 59));
        newGame.setPiece(new King(Color.WHITE, 60, false));
        newGame.setPiece(new Bishop(Color.WHITE, 61));
        newGame.setPiece(new Knight(Color.WHITE, 62));
        newGame.setPiece(new Rook(Color.WHITE, 63, false));
        for (int i = 0; i < 8; i++) {
            newGame.setPiece(new Pawn(Color.WHITE, (48 + i)));
        }
        newGame.setCurrentPlayer(Color.WHITE);
        return newGame.setGame();
    }

    /**
     * @param move tah ktory chceme vykonat
     * @return MakeMove ktory urcuje ci je danny tah mozne vykonat
     */
    public MakeMove makeMove(final Move move) {
        if (!this.currentPlayer.getMoves().contains(move)) {
            return new MakeMove(this, move, false);
        }
        final Board newBoard = move.execute();
        if (newBoard.currentPlayer.getOponent().isCheck()) {
            return new MakeMove(newBoard, null, false);
        }
        return new MakeMove(newBoard, move, true);
    }

    /**
     * @return vrati vsetky aktivne figurky na sachovnici
     */
    public Collection<Piece> getAllActivePieces() {
        final List<Piece> activePieces = new ArrayList<>();
        activePieces.addAll(this.whitePieces);
        activePieces.addAll(this.blackPieces);
        return activePieces;
    }

    /**
     * @param pieces zoznam figuriek pre ktore chceme ziskat mozne tahy
     * @return vrati vsetky mozne tahy pre figurky v zozname
     */
    public Collection<Move> getMoves(final Collection<Piece> pieces) {
        final List<Move> moves = new ArrayList<>();
        for (final Piece p : pieces) {
            moves.addAll(p.getMoves(this));
        }
        return moves;
    }

    /**
     * @return vrati vsetky mozne tahy
     */
    public Collection<Move> getAllMoves() {
        final List<Move> moves = new ArrayList<>();
        moves.addAll(this.whitePlayer.getMoves());
        moves.addAll(this.blackPlayer.getMoves());
        return moves;
    }

    /**
     * @return vrati aktualneho hraca
     */
    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    /**
     * @param color farba hraca
     * @return hraca s opacnou farbou
     */
    public Player getOpponentPlayer(final Color color) {
        if (color == Color.WHITE) {
            return this.blackPlayer;
        }
        return this.whitePlayer;
    }

    /**
     * @param position pozicia policka
     * @return policko
     */
    public Square getSquare(final int position) {
        for (final Square square : this.board) {
            if (square.getPosition() == position) {
                return square;
            }
        }
        return null;
    }

    /**
     * @return vsetky biele figurky
     */
    public Collection<Piece> getWhitePieces() {
        return this.whitePieces;
    }

    /**
     * @return vsetky cierne figurky
     */
    public Collection<Piece> getBlackPieces() {
        return this.blackPieces;
    }

    /**
     * vytvorí políčka pre novu šachovú dosku
     *
     * @param game Objekt ktorý obsahuje informácie o rozpoložení hry, a aktuálneho
     *             hráča
     * @return List políčok šachovnice
     */
    private List<Square> newBoard(final Game game) {
        final Square[] square = new Square[64];
        for (int i = 0; i < 64; i++) {
            square[i] = new Square(i, game.getPiece().get(i));
        }
        return List.of(square);
    }

    /**
     * 
     *
     * @param board zoznam políčok šachovnice
     * @param color Farba figuriek
     * @return vrati zoznam aktivnych figuriek pre danu farbu
     */
    private Collection<Piece> getAllActivePieces(final List<Square> board, final Color color) {
        final List<Piece> activePieces = new ArrayList<>();
        for (final Square square : board) {
            if (!square.isFree()) {
                final Piece piece = square.getPiece();
                if (piece.getColor() == color) {
                    activePieces.add(piece);
                }
            }
        }
        return activePieces;
    }
}
