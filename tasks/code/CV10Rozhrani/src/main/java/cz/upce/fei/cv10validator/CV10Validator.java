package cz.upce.fei.cv10validator;

public class CV10Validator {

    public static void main(String[] args) {
        Validator[] validatory = new Validator[] { 
            new NeniZapornyValidator(-5),
            new JeVetsiNezValidator(2, 5),
            new RetezecNeniPrazdnyValidator("Zkouska z matematiky"),
            new RetezecNeniPrazdnyValidator(""),
            new RetezecNeniPrazdnyValidator("         ")
        };
        
        for (Validator validator : validatory) {
            System.out.println(validator);
            System.out.println(validator.validuj());
            System.out.println(validator.dejChybovouHlasku());
        }
    }
}
