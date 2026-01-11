package ex2;

public class Personne {
	  String nom;
	    int age;

	    Personne(String nom, int age) {
	        this.nom = nom;
	        this.age = age;
	    }

	    public String toString() {
	        return nom + " - " + age;
	    }
}
