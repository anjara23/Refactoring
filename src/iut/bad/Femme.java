package iut.bad;

public class Femme extends Humain{

    public Femme(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }
    public static void main(String[] args) {
        Homme h = new Homme("Kishimoto", "Kenji", 23);
        Femme f = new Femme("Ferrars", "Juliette", 22);
        h.ami(f);
    }

}
