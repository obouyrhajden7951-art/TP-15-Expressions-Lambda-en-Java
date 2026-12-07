package Tp.ex;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.LongStream;

public class Memoizer {

    /**
     * Retourne une version "mémoïsée" de la fonction : chaque résultat est
     * calculé une seule fois, puis servi depuis le cache pour la même entrée.
     */
    public static <K, V> Function<K, V> memoize(Function<K, V> fonction) {
        // Le cache est capturé par la lambda retournée (variable effectivement finale).
        Map<K, V> cache = new ConcurrentHashMap<>();

        // computeIfAbsent : si la clé existe, retourne la valeur en cache ;
        // sinon appelle "fonction", stocke le résultat et le retourne.
        return key -> cache.computeIfAbsent(key, fonction);
    }

    public static void main(String[] args) {

        // Fonction "coûteuse" simulée : factorielle avec trace d'exécution.
        Function<Integer, Long> factorielle = n -> {
            System.out.println("Calcul de " + n + "!");
            return LongStream.rangeClosed(1, n).reduce(1L, (a, b) -> a * b);
        };

        Function<Integer, Long> factorielleMemo = memoize(factorielle);

        System.out.println(factorielleMemo.apply(5)); // affiche "Calcul de 5!" puis 120
        System.out.println(factorielleMemo.apply(5)); // 120 directement : résultat en cache
        System.out.println(factorielleMemo.apply(6)); // nouvelle entrée : recalcul
    }
}
