package ex3;

import java.util.Arrays;
import java.util.List;

public class MnipCollection {

	public static void main(String[] args) {
	
		List<Etudiant> etudiants = Arrays.asList(
		        new Etudiant("Ali", 12.5),
		        new Etudiant("Yara", 7.0),
		        new Etudiant("Samir", 18.0),
		        new Etudiant("Nada", 6.0),
		        new Etudiant("Yassine", 20.0)
		);

		// Filtrer, trier et extraire les noms en majuscules
		List<String> noms = etudiants.stream()
		        .filter(e -> e.moyenne > 10)             
		        .sorted((e1, e2) ->                       
		                Double.compare(e2.moyenne, e1.moyenne))
		        .map(e -> e.nom.toUpperCase())           
		        .toList();

		System.out.println("Étudiants admis : " + noms);

		
		double moyenneGenerale = etudiants.stream()
		        .mapToDouble(e -> e.moyenne)
		        .average()
		        .orElse(0);

		System.out.println("Moyenne générale : " + moyenneGenerale);

	}

}
