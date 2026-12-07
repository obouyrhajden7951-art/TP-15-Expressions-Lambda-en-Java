package Tp.ex;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasique {
    public static void main(String[] args) {

        List<Integer> nombres = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> resultat = nombres.stream()   // SOURCE : crée le flux
            .filter(n -> n % 2 == 0)                // INTERMÉDIAIRE : garde les pairs -> 2,4,6,8,10
            .map(n -> n * 2)                        // INTERMÉDIAIRE : double -> 4,8,12,16,20
            .collect(Collectors.toList());          // TERMINALE : déclenche tout et collecte

        System.out.println("Résultat : " + resultat); // [4, 8, 12, 16, 20]

        // Démonstration de la paresse (lazy) : sans opération terminale,
        // le peek ci-dessous n'affiche RIEN.
        nombres.stream().peek(n -> System.out.println("jamais affiché : " + n));

        // Avec une opération terminale (count), le flux est exécuté.
        long nb = nombres.stream()
            .filter(n -> n > 5)
            .count();
        System.out.println("Nombres > 5 : " + nb); // 5
    }
}