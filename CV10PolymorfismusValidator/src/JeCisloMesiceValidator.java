public class JeCisloMesiceValidator implements Validator{
    private int parametr;

    public JeCisloMesiceValidator(int parametr) {
        this.parametr = parametr;
    }

    @Override
    public boolean validuj() {
        if (parametr >= 1 && parametr <= 12)
            return true;

        return false;
    }

    @Override
    public String dejChybovouHlasku() {
        if (validuj())
            return "INFO: " + this.getParametr() + " je cislo mesice";

        return "INFO: " + this.getParametr() + " neni cislo mesice";
    }

    public int getParametr() {
        return parametr;
    }

    public void setParametr(int parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "JeCisloMesiceValidator{" +
                "parametr=" + parametr +
                '}';
    }
}
