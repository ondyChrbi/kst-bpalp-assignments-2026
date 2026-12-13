package cz.upce.fei.cv10;

/** Demonstrace navrhoveho vzoru Strategy na platbach. */
public class Aplikace {
    // QR kod: aby se nerozpadl, nastav v IntelliJ font JetBrains Mono a Line spacing = 1.0
    //  - Settings > Editor > Color Scheme > Console Font (okno Run)
    //  - Settings > Tools > Terminal (Terminal)
    //  Na Windows navic pridej VM option -Dstdout.encoding=UTF-8 (v Terminalu: chcp 65001)
    // 1 = hotove, 2 = QR kod, 3 = Bitcoin
    private static final int ZPUSOB_PLATBY = 2;

    public static void main(String[] args) {
        double castka = 350.50;

        Platba platba = null;
        switch (ZPUSOB_PLATBY) {
            case 1 -> platba = new PlatbaHotove(500);
            case 2 -> platba = new PlatbaQrKodem("123456789/0100");
            case 3 -> platba = new PlatbaBitcoinem("bc1qexampleadresa", 2_000_000);
        }

        System.out.println(platba.platba(castka));
    }
}
