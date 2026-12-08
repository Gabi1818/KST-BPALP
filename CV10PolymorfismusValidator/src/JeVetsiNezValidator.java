public class JeVetsiNezValidator implements Validator{
    int hodnota;
    int parametr;

    public JeVetsiNezValidator(int hodnota, int parametr) {
        this.hodnota = hodnota;
        this.parametr = parametr;
    }

    @Override
    public boolean validuj() {
        if (parametr > hodnota)
            return true;

        return false;
    }

    @Override
    public String dejChybovouHlasku() {
        if (validuj())
            return "INFO: " + this.getParametr() + " je vetsi nez " + this.getHodnota();

        return "ERROR: " + this.getParametr() + " je mensi nez " + this.getHodnota();
    }

    public int getHodnota() {
        return hodnota;
    }

    public void setHodnota(int hodnota) {
        this.hodnota = hodnota;
    }

    public int getParametr() {
        return parametr;
    }

    public void setParametr(int parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "JeVetsiNezValidator{" +
                "hodnota=" + hodnota +
                ", parametr=" + parametr +
                '}';
    }
}
