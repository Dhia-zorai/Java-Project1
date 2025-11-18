package tp3.ex1;

public class Etudiant extends Personne {
    private int numInscri;



    public Etudiant(String nom,String prenom,int numInscri){
        super(nom, prenom);
        this.numInscri=numInscri;
    }

    public String toString(){
        return super.toString()+", Numero d'inscription: "+numInscri;
    }

    public int getNum() { return this.numInscri; }



}
