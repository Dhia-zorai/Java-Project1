package tp3.ex1;

public class Departement {
    public static void main(String[] args) {
        Etudiants studs=new Etudiants(5);

        Etudiant etud1 = new Etudiant("7amma","prenom",5435);
        studs.ajouterEtudiant(etud1);

        Etudiant etud2 = new Etudiant("walid","ddf",5435);
        studs.ajouterEtudiant(etud2);

        studs.afficherEtudiants();
    }
}
