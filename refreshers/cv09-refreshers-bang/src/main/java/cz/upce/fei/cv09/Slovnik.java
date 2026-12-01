package cz.upce.fei.cv09;

public class Slovnik {
    private final String nazevHry;
    // TODO: Aplikovat zapouzdreni spravne
    public final Karta[] balicek;
    private int pocetKaret;

    public Slovnik(String nazevHry, int kapacita) {
        this.nazevHry = nazevHry;
        this.balicek = new Karta[kapacita];
        this.pocetKaret = 0;
    }

    public boolean pridejKartu(Karta karta) {
        // TODO: Osetrit preteceni

        balicek[pocetKaret] = karta;
        pocetKaret++;
        return true;
    }

    public String getNazevHry() {
        return nazevHry;
    }

    public void vypisBalicek() {
        System.out.println("Hra: " + nazevHry);
        // TODO: prepsat na for each cyklus?
        for (int i = 0; i < pocetKaret; i++) {
            Karta karta = balicek[i];
            System.out.println(karta);
        }
    }
}
