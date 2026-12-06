package cz.upce.fei.cv10validator;

public class JeVetsiNezValidator implements Validator {
    private int parametr;
    private int hodnota;

    public JeVetsiNezValidator(int parametr, int hodnota) {
        this.parametr = parametr;
        this.hodnota = hodnota;
    }
    
    @Override
    public boolean validuj() {
        return this.getParametr() > this.getHodnota();
    }

    @Override
    public String dejChybovouHlasku() {
        if (this.validuj() == true) {
            return "INFO: " + this.getParametr() + " je vetsi nez " + this.getHodnota();
        }
        
        return "ERROR: " + this.getParametr() + " je mensi nez " + this.getHodnota() + "!";
    }

    public int getParametr() {
        return parametr;
    }

    public void setParametr(int parametr) {
        this.parametr = parametr;
    }

    public int getHodnota() {
        return hodnota;
    }

    public void setHodnota(int hodnota) {
        this.hodnota = hodnota;
    }

    @Override
    public String toString() {
        return "JeVetsiNezValidator{" + "parametr=" + parametr + ", hodnota=" + hodnota + '}';
    }
}
