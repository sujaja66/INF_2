package chess.board;

import chess.player.BlackPlayer;
import chess.player.Player;
import chess.player.WhitePlayer;

/**
 * Reprezentuje farbu šachových figúrok a hráča.
 */
public enum Color {
    BLACK {
        /**
         * @return smer pohybu
         */
        @Override
        public int getDirection() {
            return 1;
        }

        /**
         * @return reťazcová reprezentácia farby
         */
        @Override
        public String toString() {
            return "black";
        }

        /**
         * @return skrátená reprezentácia farby
         */
        @Override
        public String toStringMini() {
            return "B";
        }

        /**
         * Vyberie hráča pre čiernu farbu.
         * 
         * @param whitePlayer hráč s bielymi figúrkami
         * @param blackPlayer hráč s čiernymi figúrkami
         * @return hráč s čiernymi figúrkami
         */
        @Override
        public Player choosePlayer(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer) {
            return blackPlayer;
        }

        /**
         * Vráti súpera pre čiernu farbu.
         * 
         * @param whitePlayer hráč s bielymi figúrkami
         * @param blackPlayer hráč s čiernymi figúrkami
         * @return hráč s bielymi figúrkami
         */
        @Override
        public Player getOponent(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer) {
            return whitePlayer;
        }

        /**
         * Vráti reťazcovú reprezentáciu farby pre koniec hry.
         * 
         * @return reťazcová reprezentácia farby pre koniec hry
         */
        @Override
        public String toStringEndGame() {
            return "Cierny";
        }
    },
    WHITE {
        /**
         * Vráti smer pohybu pre bielu farbu.
         * 
         * @return smer pohybu
         */
        @Override
        public int getDirection() {
            return -1;
        }

        /**
         * Vráti reťazcovú reprezentáciu farby.
         * 
         * @return reťazcová reprezentácia farby
         */
        @Override
        public String toString() {
            return "white";
        }

        /**
         * Vráti skrátenú reprezentáciu farby.
         * 
         * @return skrátená reprezentácia farby
         */
        @Override
        public String toStringMini() {
            return "W";
        }

        /**
         * Vyberie hráča pre bielu farbu.
         * 
         * @param whitePlayer hráč s bielymi figúrkami
         * @param blackPlayer hráč s čiernymi figúrkami
         * @return hráč s bielymi figúrkami
         */
        @Override
        public Player choosePlayer(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer) {
            return whitePlayer;
        }

        /**
         * Vráti súpera pre bielu farbu.
         * 
         * @param whitePlayer hráč s bielymi figúrkami
         * @param blackPlayer hráč s čiernymi figúrkami
         * @return hráč s čiernymi figúrkami
         */
        @Override
        public Player getOponent(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer) {
            return blackPlayer;
        }

        /**
         * Vráti reťazcovú reprezentáciu farby pre koniec hry.
         * 
         * @return reťazcová reprezentácia farby pre koniec hry
         */
        @Override
        public String toStringEndGame() {
            return "Biely";
        }
    };

    private final int direction;
    private final String name;
    private final String nameMini;
    private final String nameEnd;

    Color() {
        this.direction = this.getDirection();
        this.name = this.toString();
        this.nameMini = this.toStringMini();
        this.nameEnd = this.toStringEndGame();
    }

    /**
     * Vráti smer pohybu pre farbu.
     * 
     * @return smer pohybu
     */
    public int getDirection() {
        return this.direction;
    }

    /**
     * Vráti reťazcovú reprezentáciu farby.
     * 
     * @return reťazcová reprezentácia farby
     */
    public String toString() {
        return this.name;
    }

    /**
     * Vráti skrátenú reprezentáciu farby.
     * 
     * @return skrátená reprezentácia farby
     */
    public String toStringMini() {
        return this.nameMini;
    }

    /**
     * Vráti reťazcovú reprezentáciu farby pre koniec hry.
     * 
     * @return reťazcová reprezentácia farby pre koniec hry
     */
    public String toStringEndGame() {
        return this.nameEnd;
    }

    /**
     * Vyberie hráča pre farbu.
     * 
     * @param whitePlayer hráč s bielymi figúrkami
     * @param blackPlayer hráč s čiernymi figúrkami
     * @return hráč s figúrkami danej farby
     */
    public abstract Player choosePlayer(WhitePlayer whitePlayer, BlackPlayer blackPlayer);

    /**
     * Vráti súpera pre farbu.
     * 
     * @param whitePlayer hráč s bielymi figúrkami
     * @param blackPlayer hráč s čiernymi figúrkami
     * @return hráč s figúrkami opačnej farby
     */
    public abstract Player getOponent(WhitePlayer whitePlayer, BlackPlayer blackPlayer);
}
