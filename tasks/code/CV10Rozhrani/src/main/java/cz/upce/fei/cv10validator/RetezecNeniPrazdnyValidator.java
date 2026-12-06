package cz.upce.fei.cv10validator;

public class RetezecNeniPrazdnyValidator implements Validator {
    private String parametr;

    public RetezecNeniPrazdnyValidator(String parametr) {
        this.parametr = parametr;
    }
    
    @Override
    public boolean validuj() {
        return !this.getParametr().isBlank();
    }

    @Override
    public String dejChybovouHlasku() {
        if (this.validuj()) {
            return "INFO: " + this.getParametr() + " neni prazdny!";
        }
        
        return "ERROR: " + this.getParametr() + " je prazdny!";
    }

    public String getParametr() {
        return parametr;
    }

    public void setParametr(String parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "RetezecNeniPrazdnyValidator{" + "parametr=" + parametr + '}';
    }
}
