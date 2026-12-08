package cz.upce.fei.cv11;

public class PlanOperaci {
    private BinarniOperace[] operace;
    private int pocetOperaci;

    public PlanOperaci() {
        this.operace = new BinarniOperace[5];
        pocetOperaci = 0;
    }

    public void pridejOperaci(BinarniOperace operace) {
        this.operace[pocetOperaci] = operace;
        this.pocetOperaci++;
    }

    public void provedOperace(double prvniOperand, double druhyOperand) {
        for (int i = 0; i < pocetOperaci; i++){
            BinarniOperace operace = this.operace[i];

            System.out.println(operace.vypocitej(prvniOperand, druhyOperand));
        }
    }
}
