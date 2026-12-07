package Tp.ex;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamAvance {
    public static void main(String[] args) {

        List<String> mots = Arrays.asList("java", "python", "java", "c", "python", "java");

        // groupingBy(classifieur, collecteur aval) :
        //  - m -> m : on regroupe par le mot lui-même
        //  - counting() : pour chaque groupe, on compte les éléments
        // Résultat : Map<String, Long>. L'ordre d'affichage d'une HashMap n'est pas garanti.
        Map<String, Long> comptage = mots.stream()
            .collect(Collectors.groupingBy(m -> m, Collectors.counting()));
        System.out.println("Comptage : " + comptage); // {c=1, java=3, python=2} (ordre variable)

        // mapToInt : transforme en IntStream (évite le boxing), puis sum().
        // String::length est une référence de méthode d'instance.
        int sommeLongueurs = mots.stream()
            .mapToInt(String::length)
            .sum();
        System.out.println("Somme des longueurs : " + sommeLongueurs); // 4+6+4+1+6+4 = 25

        // reduce : combine tous les éléments en un seul.
        // Sans valeur initiale, retourne un Optional (le flux pourrait être vide).
        Optional<String> concat = mots.stream()
            .distinct()                      // supprime les doublons
            .reduce((a, b) -> a + "," + b);  // assemble avec des virgules
        System.out.println("Concaténation : " + concat.orElse("")); // java,python,c

        // flatMap : "aplatit" un flux de listes en un seul flux.
        List<List<Integer>> listes = Arrays.asList(
            Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5));
        List<Integer> aplati = listes.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Aplati : " + aplati); // [1, 2, 3, 4, 5]
    }
}