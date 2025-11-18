package tp3.ex1;

public class Etudiants{

    private Etudiant[] listeEtudiants;
    private int nbEtudiants ;

    public Etudiants(int n){
        this.listeEtudiants=new Etudiant[n];
        this.nbEtudiants=0;
    }

    void ajouterEtudiant (Etudiant e){
        if(trouvee(e)){
            System.out.println("Etudiant deja existant");
        }
        else if(listeEtudiants.length==nbEtudiants){
            System.out.println("Taille maximale du tablaux est atteint");
        }
        else {
            listeEtudiants[nbEtudiants++]=e;
            System.out.println("Etudiant ajouter avec success");
        }

    }
    boolean trouvee(Etudiant e){

        for (int i=0;i<nbEtudiants;i++){
            if (listeEtudiants[i].getNum()==e.getNum())
                return true;
        }
        return false;
    }
    Etudiant rechercherEtudiant (int num) {
        for (int i=0;i<nbEtudiants;i++){
            //If nom was public matest7a9ech el getter tajjam ta3mel listeEtudiants[i].num()
            //otherwise nahh
            if (listeEtudiants[i].getNum()==num)
                return listeEtudiants[i];
        }
        return null;
    }

    void afficherEtudiants(){
        for (int i=0;i<nbEtudiants;i++){
            System.out.println("Etudiant numero: "+i);
            System.out.println(listeEtudiants[i].toString());
        }
    }

}


