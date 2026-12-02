package Techstore2;

public abstract class Personne {
	private String nom;
    private int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public int getAge() { return age; }
    public void setNom(String nom) { this.nom = nom; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Nom : " + nom + ", âge : " + age;
    }
}


