package Partie2;

import Partie1.*;

public class TestBibliotheque {
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque(5);

        Livre livre1 = new Livre("Livre1", 1, "Auteur1", 100);
        Livre livre2 = new Livre("Livre2", 2, "Auteur2", 150);
        Document doc1 = new Document("Document1", 3);
        biblio.ajouter(livre1);
        biblio.ajouter(livre2);
        biblio.ajouter(doc1);
        System.out.println("Tous les documents:");
        biblio.afficher();
        System.out.println("Nombre de documents: " + biblio.getNbrDocs());
        System.out.println("Auteurs des livres:");
        biblio.afficherAuteurs();
        biblio.modifierDoc(1);
        System.out.println("Après modification du livre 1:");
        biblio.afficher();
        biblio.supprimer(livre2);
        System.out.println("Après suppression du livre 2:");
        biblio.afficher();
        System.out.println("Nombre de documents: " + biblio.getNbrDocs());
        biblio.ajouter(new Livre("Livre3", 4, "Auteur3", 200));
        biblio.ajouter(new Livre("Livre4", 5, "Auteur4", 250));
        boolean added = biblio.ajouter(new Livre("Livre5", 6, "Auteur5", 300));
        System.out.println("Ajout du 6ème livre réussi ? " + added);
        System.out.println("État final de la bibliothèque:");
        biblio.afficher();
    }
}