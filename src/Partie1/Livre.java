package Partie1;

public class Livre extends Document {
    private String auteur;
    private int nbrPages;

    public Livre(String titre, double numEnreg, String auteur, int nbrPages) {
        super(titre, numEnreg);
        this.auteur = auteur;
        this.nbrPages = nbrPages;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getNbrPages() {
        return nbrPages;
    }

    public void setNbrPages(int nbrPages) {
        this.nbrPages = nbrPages;
    }
    @Override
    public String toString() {
        return super.toString() + ", auteur=" + auteur + ", nbrPages=" + nbrPages;
    }
}
