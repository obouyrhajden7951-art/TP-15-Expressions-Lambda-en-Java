package Tp.ex;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class InterfacesStandard {
    public static void main(String[] args) {

        // Predicate<T> : prend un T, retourne un boolean (méthode test).
        // Ici : teste si un entier est pair.
        Predicate<Integer> estPair = n -> n % 2 == 0;
        System.out.println("4 est pair ? " + estPair.test(4)); // true
        System.out.println("7 est pair ? " + estPair.test(7)); // false

        // Function<T, R> : transforme un T en R (méthode apply).
        // Ici : Integer -> Integer (on double la valeur).
        Function<Integer, Integer> doubler = n -> n * 2;
        System.out.println("Double de 5 : " + doubler.apply(5)); // 10

        // Consumer<T> : consomme un T et ne retourne rien (méthode accept).
        // Utile pour les "effets de bord" : affichage, écriture, etc.
        Consumer<String> afficher = msg -> System.out.println("Message : " + msg);
        afficher.accept("Bonjour");

        // Supplier<T> : ne prend rien, fournit un T (méthode get).
        // Bonus : la 4e interface courante, citée dans le cours.
        Supplier<String> fournisseur = () -> "Valeur fournie";
        System.out.println(fournisseur.get());
    }
}
