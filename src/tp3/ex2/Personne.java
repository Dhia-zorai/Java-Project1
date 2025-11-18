package tp3.ex2;

public class Personne {
    private String nom;

    public Personne(String nom){
        this.nom=nom;
    }
    @Override
    public String toString() {
        return "Je suis "+this.nom;
    }

    public String getNom(){
        return this.nom;
    }
}
