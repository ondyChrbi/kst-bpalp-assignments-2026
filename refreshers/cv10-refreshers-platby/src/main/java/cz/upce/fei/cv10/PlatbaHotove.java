package cz.upce.fei.cv10;

// TODO: Rozhrani
/** Platba hotovosti, pocita zbytek k vraceni. */
public class PlatbaHotove implements Platba {
    private double prijatoOdZakaznika;

    public PlatbaHotove(double prijatoOdZakaznika) {
        this.prijatoOdZakaznika = prijatoOdZakaznika;
    }

    @Override
    public String platba(double castka) {
        if (prijatoOdZakaznika < castka) {
            return String.format("Platba hotove: k uhrade %.2f Kc, chybi %.2f Kc", castka, castka - prijatoOdZakaznika);
        }
        return String.format("Zaplatte hotove %.2f Kc, vratime vam %.2f Kc", castka, prijatoOdZakaznika - castka);
    }
}
