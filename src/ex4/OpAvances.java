package ex4;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OpAvances {

	public static void main(String[] args) {
	
		
		List<Etudiant> etudiants = Arrays.asList(
		        new Etudiant("Ali", 14, Arrays.asList("Math", "Java")),
		        new Etudiant("Ahmed", 15, Arrays.asList("IA", "Web")),
		        new Etudiant("Sara", 16, Arrays.asList("Java", "IA")),
		        new Etudiant("Omar", 12, Arrays.asList("Math", "Web"))
		);

		Map<String, List<Etudiant>> parMention =
		        etudiants.stream()
		                .collect(Collectors.groupingBy(
		                        e -> mention(e.moyenne)
		                ));
		

		parMention.forEach((mention, liste) -> {
		    System.out.println(mention + " : ");
		    liste.forEach(e -> System.out.println("  " + e.nom));
		});
		

		DoubleSummaryStatistics stats =
		        etudiants.stream()
		                .mapToDouble(e -> e.moyenne)
		                .summaryStatistics();

		System.out.println("Min     : " + stats.getMin());
		System.out.println("Max     : " + stats.getMax());
		System.out.println("Moyenne : " + stats.getAverage());
		
		
		etudiants.stream()
        .flatMap(e -> e.modules.stream())
        .distinct() // travaillons directement sur modules a l'aide de flatMap
        .forEach(System.out::println);


	}
	
	static String mention(double moyenne) {
	    if (moyenne >= 16) return "M.Tres Bien";
	    if (moyenne >= 14) return "M.Bien";
	    if (moyenne >= 12) return "M.Assez Bien";
	    if (moyenne >= 10) return "M.Passable";
	    return "AJ";
	}

}
