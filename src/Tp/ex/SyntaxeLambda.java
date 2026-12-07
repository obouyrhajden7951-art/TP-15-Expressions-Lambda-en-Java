package Tp.ex;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class SyntaxeLambda {
    public static void main(String[] args) {

        // 1) Un seul paramètre : les parenthèses sont facultatives.
        Function<Integer, Integer> carre = n -> n * n;
        System.out.println("Carré de 4 : " + carre.apply(4)); // 16

        // 2) Plusieurs paramètres : les parenthèses sont obligatoires.
        BiFunction<Integer, Integer, Integer> somme = (a, b) -> a + b;
        System.out.println("Somme de 2 et 3 : " + somme.apply(2, 3)); // 5

        // 3) Corps en bloc { ... } : permet plusieurs instructions.
        // Dans ce cas, le mot-clé "return" est OBLIGATOIRE (si la lambda retourne une valeur).
        Function<Integer, String> description = n -> {
            String res = "Valeur : " + n; // première instruction
            return res;                   // return explicite
        };
        System.out.println(description.apply(10)); // Valeur : 10

        // 4) Sans paramètre : parenthèses vides obligatoires.
        Supplier<String> salut = () -> "Salut !";
        System.out.println(salut.get());

        // 5) Types explicites (facultatif, utile pour la lisibilité).
        BiFunction<Integer, Integer, Integer> max = (Integer a, Integer b) -> a > b ? a : b;
        System.out.println("Max de 7 et 9 : " + max.apply(7, 9)); // 9
    }
}
