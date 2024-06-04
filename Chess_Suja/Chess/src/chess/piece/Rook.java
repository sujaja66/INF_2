package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentuje figúkru veži v šachovej hre.
 */
public class Rook extends Piece {

    private final boolean hasMoved;

    /**
     * Konštruktor pre vytvorenie veže s danou farbou a pozíciou.
     *
     * @param color    farba veže
     * @param position pozícia veže
     */
    public Rook(final Color color, final int position, final boolean hasMoved) {
        super(PieceType.ROOK, position, color);
        this.hasMoved = hasMoved;
    }

    /**
     * @param move ťah veže
     * @return nová veža po vykonaní ťahu
     */
    @Override
    public Piece movePiece(final Move move) {
        return new Rook(move.getMovedPiece().getColor(), move.getFinalPosition(), true);
    }

    /**
     * @param board šachová doska
     * @return možné ťahy veže
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> possibleMove = new ArrayList<>();
        int finalPosition = 0;
        final int x = this.getPosition() / 8;
        final int y = this.getPosition() % 8;
        final int[] dx = { 1, -1, 0, 0 };
        final int[] dy = { 0, 0, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                final int nextX = x + j * dx[i];
                final int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    final int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        final Square finalSquare = board.getSquare(finalPosition);
                        if (finalSquare.isFree()) {
                            possibleMove.add(new Move(board, this, finalPosition, null, null));
                        } else if (this.getColor() != finalSquare.getPiece().getColor()) {
                            possibleMove.add(new Move(board, this, finalPosition, finalSquare.getPiece(), null));
                            break;
                        } else {
                            break;
                        }

                    }
                }
            }
        }
        return possibleMove;
    }

    /**
     * @return reťazcová reprezentácia veže
     */
    @Override
    public String toString() {
        return this.getColor().toString() + this.getPieceType().toString();
    }

    public boolean getHasMoved() {
        return this.hasMoved;
    }
}