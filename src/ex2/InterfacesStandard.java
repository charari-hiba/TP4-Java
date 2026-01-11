package ex2;
import java.util.*;
import java.util.function.Predicate;
import java.util.function.Function;

public class InterfacesStandard {

	public static void main(String[] args) {
		
		
//FILTRER UNE LISTE D'ENTIERS
        List<Integer> nombres = Arrays.asList(3, 8, 12, 15, 20, 7);

        Predicate<Integer> pair = n -> n % 2 == 0;
        Predicate<Integer> superieur10 = n -> n > 10;

        nombres.stream()
               .filter(pair.and(superieur10))
               .forEach(System.out::println); 
        
        
        System.out.println(" ");
//TRANSFORMER UNE LISTE DE STRING
        List<String> mots = Arrays.asList("hiba", "ghita", "soumia");

        Function<String, String> Majuscule = s -> s.toUpperCase();
        Function<String, Integer> longueur = s -> s.length();

        mots.stream()
            .map(Majuscule)
            .forEach(System.out::println);

        mots.stream()
            .map(longueur)
            .forEach(System.out::println);
        
        
        System.out.println(" ");  
        //PERSONNALICATION DU COMPARATOR POUR UN OBJET COMPLEXE(PERSONNE)
        List<Personne> personnes = Arrays.asList(
                new Personne("Ali", 25),
                new Personne("Sara", 20),
                new Personne("Omar", 30),
                new Personne("Amir", 30)
        );

        Comparator<Personne> compAgeNom =
                (p1, p2) -> {
                    int r = Integer.compare(p1.age, p2.age);
                    return (r != 0) ? r : p1.nom.compareTo(p2.nom);
                };
                
                personnes.stream()
                .sorted(compAgeNom)
                .forEach(p -> System.out.println(p.nom));

	}

}
