package tp3.ex2;

public class Menuisier extends Personne {

    public Menuisier(String nom){
        super(nom);
    }

    @Override
    public String toString() {
        return "Je suis "+this.getNom()+ " le Menuisier";
    }
}
