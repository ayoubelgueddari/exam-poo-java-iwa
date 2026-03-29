package Partie1;

public class Manuel extends Livre{
    private int niveau;

    public Manuel(String titre, double numEnreg, String auteur, int nbrPages, int niveau) {
        super(titre, numEnreg, auteur, nbrPages);
        this.niveau = niveau;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    @Override
    public String toString() {
        return super.toString() + ", niveau=" + niveau;
    }
}
