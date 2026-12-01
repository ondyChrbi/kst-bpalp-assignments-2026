package cz.upce.fei.cv09;

public class Aplikace {
    public static void main(String[] args) {
        Slovnik slovnik = new Slovnik("Bang - Zakladni hra", 10);

        Karta kartaWellsFargo = new Karta();
        Karta kartaIndiani = new Karta();

        slovnik.pridejKartu(kartaWellsFargo);
        slovnik.pridejKartu(kartaIndiani);
        slovnik.vypisBalicek();
    }
}
