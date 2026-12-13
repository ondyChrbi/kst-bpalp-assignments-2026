package cz.upce.fei.cv10;

/** Platba Bitcoinem, prepocita castku na BTC. */
public class PlatbaBitcoinem implements Platba {
    private String adresaPenezenky;
    private double kurzBtcKCZK;

    public PlatbaBitcoinem(String adresaPenezenky, double kurzBtcKCZK) {
        this.adresaPenezenky = adresaPenezenky;
        this.kurzBtcKCZK = kurzBtcKCZK;
    }

    @Override
    public String platba(double castka) {
        return String.format("Poslete %.8f BTC (%.2f Kc) na penezenku %s", castka / kurzBtcKCZK, castka, adresaPenezenky);
    }
}
