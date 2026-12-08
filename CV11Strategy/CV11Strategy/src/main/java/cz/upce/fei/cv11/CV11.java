package cz.upce.fei.cv11;

public class CV11 {

    public static void main(String[] args) {
        PlanOperaci plan1 = new PlanOperaci();

        BinarniOperace nasobeni = new Nasobeni();
        System.out.println(provedOperaci(42, 16, nasobeni));

//        BinarniOperace odcitani = new BinarniOperace() {
//            @Override
//            public double vypocitej(double prvniOperand, double druhyOperand) {
//                return prvniOperand - druhyOperand;
//            }
//        };

        BinarniOperace odcitani = (prvniOperand, druhyOperand) -> prvniOperand - druhyOperand;
        System.out.println(provedOperaci(10, 5, odcitani));

        BinarniOperace deleni = (prvniOperand, druhyOperand) -> prvniOperand / druhyOperand;
        System.out.println(provedOperaci(10, 5, deleni));

        BinarniOperace mocnina = (prvniOperand, druhyOperand) -> Math.pow(prvniOperand, druhyOperand);
        System.out.println(provedOperaci(10, 2, mocnina));

        // TODO otestovat binarni operaci pomoci staticke metody provedOperaci
        // TODO Nasledne binarni operaci pridat do planu operaci a provest vsechny operace v planu

        System.out.println("operace:");
        plan1.pridejOperaci(nasobeni);
        plan1.pridejOperaci(odcitani);
        plan1.pridejOperaci(deleni);
        plan1.pridejOperaci(mocnina);

        plan1.provedOperace(10, 2);
        plan1.provedOperace(5, 3);
    }

    public static double provedOperaci(double prvni, double druhy, BinarniOperace operace) {
        return operace.vypocitej(prvni, druhy);
    }
}
