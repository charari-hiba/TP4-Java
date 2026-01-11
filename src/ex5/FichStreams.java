package ex5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class FichStreams {

	public static void main(String[] args) {

		        Path chemin = Path.of("src/ex5/texte.txt"); 
		        
		        try (Stream<String> lignes = Files.lines(chemin)) {
		        	
		            List<String> mots = lignes
		                    .flatMap(ligne -> Stream.of(ligne.split("\\s+")))
		                    .filter(mot -> !mot.isEmpty())
		                    .toList();//ou bien  .count();

		            //Nombre total de mots
		            long nombreMots = mots.size();

		            // Mot plus long
		            String motPlusLong = mots.stream()
		                    .max(Comparator.comparingInt(String::length))
		                    .orElse("");

		            //Mots commençant par voyelle
		            List<String> motsVoyelles = mots.stream()
		                    .filter(mot -> mot.matches("(?i)^[aeiouy].*")) 
		                    .toList();

		           
		            System.out.println("Nombre de mots : " + nombreMots);
		            System.out.println("Mot le plus long : " + motPlusLong);
		            System.out.println("Mots commençant par une voyelle : " + motsVoyelles);

		        } catch (IOException e) {
		            System.err.println("Erreur lecture fichier : " + e.getMessage());
		        }


	}

}
