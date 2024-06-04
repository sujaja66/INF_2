package chess.piece;

/**
 * Reprezentuje typy šachových figur.
 */
public enum PieceType {

    /**
     * Pesiak.
     */
    PAWN {
        @Override
        public String toString() {
            return "Pawn";
        }

        @Override
        public String toStringMini() {
            return "P";
        }

    },
    /**
     * Kôň.
     */
    KNIGHT {
        @Override
        public String toString() {
            return "Knight";
        }

        @Override
        public String toStringMini() {
            return "N";
        }

    },
    /**
     * Veža.
     */
    ROOK {
        @Override
        public String toString() {
            return "Rook";
        }

        @Override
        public String toStringMini() {
            return "R";
        }

    },
    /**
     * Strelec.
     */
    BISHOP {
        @Override
        public String toString() {
            return "Bishop";
        }

        @Override
        public String toStringMini() {
            return "B";
        }

    },
    /**
     * Kráľovná.
     */
    QUEEN {
        @Override
        public String toString() {
            return "Queen";
        }

        @Override
        public String toStringMini() {
            return "Q";
        }

    },
    /**
     * Kráľ.
     */
    KING {
        @Override
        public String toString() {
            return "King";
        }

        @Override
        public String toStringMini() {
            return "K";
        }
    };

    private final String name;
    private final String nameMini;

    PieceType() {
        this.name = this.toString();
        this.nameMini = this.toStringMini();
    }

    /**
     * @return názov typu šachovej figúry
     */
    public String toString() {
        return this.name;
    }

    /**
     * @return skrátený názov typu šachovej figúry
     */
    public String toStringMini() {
        return this.nameMini;
    }
}
