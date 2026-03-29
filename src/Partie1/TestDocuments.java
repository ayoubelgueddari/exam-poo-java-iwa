package Partie1;

public class TestDocuments {
    public static void main(String[] args) {
        Document document = new Document("Partie1.Document general", 1);
        Livre livre = new Livre("Les Miserables", 2, "Victor Hugo", 300);
        Roman roman = new Roman("Antigone", 3, "Jean Anouilh", 120, 80.0);
        Manuel manuel = new Manuel("Mathematiques 2eme annee", 4, "Ahmed Benali", 250, 2);
        Revue revue = new Revue("Partie1.Revue Scientifique", 5, 5, 2024);
        Dictionnaire dictionnaire = new Dictionnaire("Partie1.Dictionnaire Francais", 6, "FR");
        Livre livre2 = new Livre("L'etranger", 7, "Albert Camus", 180);
        Roman roman2 = new Roman("Le Petit Prince", 8, "Antoine de Saint-Exupery", 100, 50.0);

        System.out.println(document);
        System.out.println(livre);
        System.out.println(roman);
        System.out.println(manuel);
        System.out.println(revue);
        System.out.println(dictionnaire);
        System.out.println(livre2);
        System.out.println(roman2);

    }
}