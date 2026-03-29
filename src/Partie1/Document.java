package Partie1;

public class Document {
    private double numEnreg;
    private String titre;

    public Document(String titre, double numEnreg) {
        this.titre = titre;
        this.numEnreg = numEnreg;
    }

    public double getNumEnreg() {
        return numEnreg;
    }

    public void setNumEnreg(double numEnreg) {
        this.numEnreg = numEnreg;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    @Override
    public String toString() {
        return "numEnreg=" + numEnreg + ", titre=" + titre ;
    }
}
