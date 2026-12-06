package cz.upce.fei.cv10validator;

public class NeniZapornyValidator implements Validator {
    private int parametr;

    public NeniZapornyValidator(int parametr) {
        this.parametr = parametr;
    }
    
    @Override
    public boolean validuj() {
        return this.getParametr() >= 0;
    }

    @Override
    public String dejChybovouHlasku() {
        if (this.validuj() == true) {
            return "INFO: Parametr " + this.getParametr() + " je kladny!";
        }
        
        return "ERROR: " + this.getParametr() + " je zaporny!";
    }

    public int getParametr() {
        return parametr;
    }

    public void setParametr(int parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "NeniZapornyValidator{" + "parametr=" + parametr + '}';
    }
}
