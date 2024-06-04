package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentuje figúru Pešiaka v šachovej hre.
 */
public class Pawn extends Piece {
    /**
     * Konštruktor pre vytvorenie Pešiaka s danou farbou a pozíciou..
     * 
     * @param color    farba pesiaka
     * @param position pozícia pesiaka
     */
    public Pawn(final Color color, final int position) {
        super(PieceType.PAWN, position, color);
    }

    /**
     * @param move ťah pesiaka
     * @return nový Pešiak po vykonaní ťahu
     */
    @Override
    public Piece movePiece(final Move move) {
        return new Pawn(move.getMovedPiece().getColor(), move.getFinalPosition());
    }

    /**
     * @param board šachová doska
     * @return možné ťahy pesiaka
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        int dy;
        int nextY;
        Square finalSquare;
        Square finalAttackSquare1;
        Square finalAttackSquare2;
        final int direction = this.getColor().getDirection();
        final int x = getPosition() % 8;
        final int y = getPosition() / 8;
        if ((y == 1 || y == 6) && board.getSquare(getPosition() + 8 * direction).isFree()) {
            dy = 2;
            nextY = y + dy * direction;
            if (nextY >= 0 && nextY < 8) {
                finalPosition = nextY * 8 + x;
                finalSquare = board.getSquare(finalPosition);
                if (finalSquare.isFree()) {
                    posibleMove.add(new Move(board, this, finalPosition, null, null));
                }
            }
        }
        dy = 1;
        nextY = y + dy * direction;
        if (nextY >= 0 && nextY < 8) {
            nextY = y + dy * direction;
            finalPosition = nextY * 8 + x;
            finalSquare = board.getSquare(finalPosition);
            if (finalPosition >= 0 && finalPosition < 64) {
                if (finalSquare.isFree()) {
                    if ((nextY == 0 || nextY == 7)) {
                        posibleMove
                                .add(new Move(board, this, finalPosition, null,
                                        new Queen(this.getColor(), finalPosition)));
                    } else {
                        posibleMove.add(new Move(board, this, finalPosition, null, null));
                    }
                }
            }
            if (x + 1 < 8) {
                finalAttackSquare1 = board.getSquare(finalPosition + 1);
                if (!finalAttackSquare1.isFree()) {
                    if (this.getColor() != finalAttackSquare1.getPiece().getColor()) {
                        if ((nextY == 0 || nextY == 7)) {
                            posibleMove.add(new Move(board, this, finalAttackSquare1.getPosition(),
                                    finalAttackSquare1.getPiece(),
                                    new Queen(this.getColor(), finalAttackSquare1.getPosition())));
                        } else {
                            posibleMove.add(new Move(board, this, finalAttackSquare1.getPosition(),
                                    finalAttackSquare1.getPiece(), null));
                        }
                    }
                }
            }

            if (x - 1 >= 0) {
                finalAttackSquare2 = board.getSquare(finalPosition - 1);
                if (!finalAttackSquare2.isFree()) {
                    if (this.getColor() != finalAttackSquare2.getPiece().getColor()) {
                        if ((nextY == 0 || nextY == 7)) {
                            posibleMove.add(new Move(board, this, finalAttackSquare2.getPosition(),
                                    finalAttackSquare2.getPiece(),
                                    new Queen(this.getColor(), finalAttackSquare2.getPosition())));
                        } else {
                            posibleMove.add(new Move(board, this, finalAttackSquare2.getPosition(),
                                    finalAttackSquare2.getPiece(), null));
                        }
                    }
                }
            }

        }
        return posibleMove;
    }

    /**
     * @return textová reprezentácia figúry Pešiak
     */
    @Override
    public String toString() {
        return this.getColor().toString() + this.getPieceType().toString();
    }

}