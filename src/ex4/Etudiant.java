package ex4;

import java.util.List;

public class Etudiant {
	
	    String nom;
	    double moyenne;
	    List<String> modules;// pour collection imbriquees

	    Etudiant(String nom, double moyenne, List<String> modules) {
	        this.nom = nom;
	        this.moyenne = moyenne;
	        this.modules = modules;
	    }
	

}
