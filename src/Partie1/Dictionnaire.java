package Partie1;

public class Dictionnaire extends Document{
    private String lang;

    public Dictionnaire(String titre, double numEnreg, String lang) {
        super(titre, numEnreg);
        this.lang = lang;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    @Override
    public String toString() {
        return super.toString() + ", lang=" + lang;
    }
}
