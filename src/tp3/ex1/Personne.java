package tp3.ex1;

public class Personne {
    private String nom, prenom;

    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    //converti lclasse lstring to simplify l'affichage
    public String toString() {
        return "Nom: " + nom + ", Prenom: " + prenom;
    }
}
