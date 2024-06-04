package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentujúca figúru koňa v šachovej hre.
 */
public class Knight extends Piece {
    /**
     * Konštruktor pre vytvorenie jazdca s danou farbou a pozíciou.
     *
     * @param color    farba jazdca
     * @param position pozícia jazdca
     */
    public Knight(final Color color, final int position) {
        super(PieceType.KNIGHT, position, color);
    }

    /**
     * @param move ťah koňa
     * @return nový kôň
     */
    @Override
    public Piece movePiece(final Move move) {
        return new Knight(move.getMovedPiece().getColor(), move.getFinalPosition());
    }

    /**
     * @param board šachová doska
     * @return možné ťahy jazdca
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        final int x = this.getPosition() / 8;
        final int y = this.getPosition() % 8;
        final int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        final int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };
        for (int i = 0; i < 8; i++) {
            final int nextX = x + dx[i];
            final int nextY = y + dy[i];
            if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                finalPosition = nextX * 8 + nextY;
                final Square finalSquare = board.getSquare(finalPosition);
                final Piece piece = finalSquare.getPiece();
                if (finalSquare.isFree()) {
                    posibleMove.add(new Move(board, this, finalPosition, null, null));
                } else if (this.getColor() != piece.getColor()) {
                    posibleMove.add(new Move(board, this, finalPosition, finalSquare.getPiece(), null));
                }
            }
        }

        return posibleMove;
    }

    /**
     * @return reťazcová reprezentácia veže
     */
    @Override
    public String toString() {
        return this.getColor().toString() + this.getPieceType().toString();
    }
}
