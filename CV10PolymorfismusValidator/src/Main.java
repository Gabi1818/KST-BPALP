public class Main {
    static void main() {
//        NeniZapornyValidator validator = new NeniZapornyValidator(5);
//        boolean validace = validator.validuj();
//        String chybovaHlaska = validator.dejChybovouHlasku();
//        System.out.println(validace);
//        System.out.println(chybovaHlaska);

        Validator[] validatory = new Validator[]{
                new NeniZapornyValidator(-5),
                new JeVetsiNezValidator(2, 5),
                new RetezecNeniPrazdnyValidator("ahoj"),
                new RetezecNeniPrazdnyValidator(""),
                new RetezecNeniPrazdnyValidator("           "),
                new JeCisloMesiceValidator(14),
                new JeCisloMesiceValidator(5),
                new JeEmailValidator("afeareturn@"),
                new JeEmailValidator("ajhe")
        };

        for (Validator validator : validatory){
            System.out.println(validator.validuj());
            System.out.println(validator.dejChybovouHlasku());
        }
    }
}
