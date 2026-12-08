public class NeniZapornyValidator implements Validator {
    private int parametr;

    public NeniZapornyValidator(int parametr) {
        this.parametr = parametr;
    }

    public boolean validuj() {
        return this.parametr > 0;
    }

    public String dejChybovouHlasku() {
        return !this.validuj() ? this.getParametr() + " je zaporny!" : "vse v poradku";
    }

    public int getParametr() {
        return this.parametr;
    }

    public void setParametr(int parametr) {
        this.parametr = parametr;
    }

    public String toString() {
        return "NeniZapornyValidator{parametr=" + this.parametr + "}";
    }
}
