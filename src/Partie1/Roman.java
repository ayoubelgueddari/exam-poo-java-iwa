package Partie1;

public class Roman extends Livre {
    private double prix;

    public Roman(String titre, double numEnreg, String auteur, int nbrPages, double prix) {
        super(titre, numEnreg, auteur, nbrPages);
        this.prix = prix;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return super.toString() + ", prix=" + prix;
    }
}
