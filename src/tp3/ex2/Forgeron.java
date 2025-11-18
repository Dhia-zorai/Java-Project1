package tp3.ex2;

public class Forgeron extends Personne{

    public Forgeron(String nom){
        super(nom);
    }

    public String toString(){
        return "Je suis "+this.getNom()+" le forgeron";
    }
}
