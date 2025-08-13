package iut.bad;

public class Humain implements Consommation{
    protected String nom;
    protected String prenom;
    protected int age;

    public Humain(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + age + ")";
    }

    public void details() {
        System.out.println(toString());
    }

    public void manger() {
        System.out.println(nom + " mange.");
    }

    public void boire() {
        System.out.println(nom + " boit.");
    }


    public void ami(Humain h, int dureeJours) {
        System.out.println(this.nom + " est ami avec " + h.nom + " depuis " + dureeJours + " jours.");
    }

    public void ami(Humain h) {
        ami(h, 100);
    }


}
