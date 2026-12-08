public class RetezecNeniPrazdnyValidator implements Validator{
    private String parametr;

    public RetezecNeniPrazdnyValidator(String parametr) {
        this.parametr = parametr;
    }

    @Override
    public boolean validuj() {
        //return "".equals(this.getParametr());
        return !this.getParametr().isBlank();
    }

    @Override
    public String dejChybovouHlasku() {
        if (validuj())
            return "INFO: parametr je prazdny";

        return "ERROR " + this.getParametr() + " neni prazdny retezec";
    }

    public String getParametr() {
        return parametr;
    }

    public void setParametr(String parametr) {
        this.parametr = parametr;
    }

    @Override
    public String toString() {
        return "RetezecNeniPrazdnyValidator{" +
                "parametr='" + parametr + '\'' +
                '}';
    }
}
