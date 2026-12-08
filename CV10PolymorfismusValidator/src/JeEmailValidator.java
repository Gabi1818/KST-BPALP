public class JeEmailValidator implements Validator{
    private String parametr;

    public JeEmailValidator(String parametr) {
        this.parametr = parametr;
    }

    @Override
    public boolean validuj() {
        if (parametr.contains("@"))
            return true;

        return false;
    }

    @Override
    public String dejChybovouHlasku() {
        if (validuj())
            return "INFO: " + this.getParametr() + " je email";

        return "ERROR: " + this.getParametr() + " neni email";
    }

    public String getParametr() {
        return parametr;
    }

    public void setParametr(String parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "JeEmailValidator{" +
                "parametr='" + parametr + '\'' +
                '}';
    }
}
