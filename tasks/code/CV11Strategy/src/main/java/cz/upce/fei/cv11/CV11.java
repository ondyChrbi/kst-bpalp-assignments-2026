package cz.upce.fei.cv11;

public class CV11 {

    public static void main(String[] args) {
        PlanOperaci plan1 = new PlanOperaci();

        // TODO otestovat binarni operaci pomoci staticke metody provedOperaci
        // TODO Nasledne binarni operaci pridat do planu operaci a provest vsechny operace v planu

        plan1.provedOperace(10, 2);
        plan1.provedOperace(5, 3);
    }

    public static double provedOperaci(double prvni, double druhy, BinarniOperace operace) {
        return operace.vypocitej(prvni, druhy);
    }
}
