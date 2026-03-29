package Partie2;

import Partie1.*;

public class Bibliotheque {
    private int capacite;
    private Document[] documents;
    private int nbrDocs;

    public Bibliotheque(int capacite) {
        this.capacite = capacite;
        this.documents = new Document[capacite];
        this.nbrDocs = 0;
    }

    public int getNbrDocs() {
        return nbrDocs;
    }

    public Document document(int i){
        if(i >= 0 && i < nbrDocs){
            return documents[i];
        }
        return null;
    }

    public boolean ajouter(Document document){
        if(nbrDocs < capacite){
            documents[nbrDocs] = document;
            nbrDocs++;
            return true;
        }
        return false;
    }

    public void afficher(){
        for(int i = 0; i < nbrDocs; i++){
            System.out.println(documents[i]);
        }
    }

    public boolean supprimer(Document document){
        for (int i = 0; i < nbrDocs; i++) {
            if (documents[i] == document) {
                for (int j = i; j < nbrDocs - 1; j++) {
                    documents[j] = documents[j + 1];
                }
                nbrDocs--;
                documents[nbrDocs] = null;
                return true;
            }
        }
        return false;
    }


    public void afficherAuteurs(){
        for(int i = 0; i < nbrDocs; i++){
            if(documents[i] instanceof Livre){
                Livre l = (Livre) documents[i];
                System.out.println(l.getAuteur());
            }
        }
    }

    public void modifierDoc(int numEnreg){
        for(int i = 0; i < nbrDocs; i++){
            if(documents[i].getNumEnreg() == numEnreg){
                documents[i].setTitre("Titre modifie");
            }
        }
    }
}