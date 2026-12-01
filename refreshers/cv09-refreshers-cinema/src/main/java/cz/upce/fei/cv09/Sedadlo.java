package cz.upce.fei.cv09;

public class Sedadlo {
    private boolean obsazene;

    public Sedadlo() {
        this(false);
    }

    public Sedadlo(boolean obsazene) {
        this.obsazene = obsazene;
    }

    public boolean isObsazene() {
        return obsazene;
    }

    public void setObsazene(boolean obsazene) {
        this.obsazene = obsazene;
    }

    @Override
    public String toString() {
        return "Sedadlo{obsazene=" + obsazene + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sedadlo)) return false;
        Sedadlo sedadlo = (Sedadlo) o;
        return obsazene == sedadlo.obsazene;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(obsazene);
    }
}
