package cz.upce.fei.cv10;

/** Platba QR kodem, vraci QR kod a cislo uctu. */
public class PlatbaQrKodem implements Platba {
    private static final String[] QR_KOD = {
            "███████████████████████████████████",
            "███ ▄▄▄▄▄ ██▄ ▄▀   ▀▀ ▄ █ ▄▄▄▄▄ ███",
            "███ █   █ █   ██▄▀ █▀  ▄█ █   █ ███",
            "███ █▄▄▄█ █ ▄█ ▄██▄▄▀█▄▀█ █▄▄▄█ ███",
            "███▄▄▄▄▄▄▄█ ▀▄▀ █ █ █▄█▄█▄▄▄▄▄▄▄███",
            "███ ▀▄ ▄ ▄▀▀ ▀▄▄▀▀▀▄ ▀ ▀▀   ▄▄█▀███",
            "████▀▄█ ▄▄██  ██ ▄ ▄█ ▀ ▀▄▀▀▀█▀████",
            "█████ ▀█▀▄█  █▄▄█▄ ▀ ▀ █▀▀▀▀▄▄█▀███",
            "███▀█ ▄  ▄ ▄    █▀█▀▄▀█ ▄▄ ▀▄▄▀████",
            "███▀▀▀█▀█▄█▄▄▀ █▀▀▀▄▄▄ ▀█▀▀▀▄ █▀███",
            "███ █▀██▄▄▀▀ ▄█▀ ▄ ▄▄▄▀  █ ▄█▄▀████",
            "███▄█████▄▄ ▄█ ██▄ ▀▄▄▄ ▄▄▄ ▀   ███",
            "███ ▄▄▄▄▄ █▀▄ ▄▀█▀█▀▄▄  █▄█ ▄▄▀████",
            "███ █   █ █ ▄▄  ▀▀▀▄▀ ▀  ▄▄▄▀ █▄███",
            "███ █▄▄▄█ █▄ ▄▀ ▀▄ ▄ ▀█▀▄    ▄ ████",
            "███▄▄▄▄▄▄▄█▄▄▄▄██▄▄███▄█▄▄███▄█████",
            "███████████████████████████████████"
    };

    // TODO: Vyresit intelliJ warming
    private String cisloUctu;

    public PlatbaQrKodem(String cisloUctu) {
        this.cisloUctu = cisloUctu;
    }

    @Override
    public String platba(double castka) {
        return String.join("\n", QR_KOD) + "\n" + "Cislo uctu: " + cisloUctu;
    }
}
