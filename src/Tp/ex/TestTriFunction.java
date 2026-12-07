package Tp.ex;

public class TestTriFunction {
    public static void main(String[] args) {

        // Lambda à trois paramètres.
        TriFunction<Integer, Integer, Integer, Integer> somme = (a, b, c) -> a + b + c;

        // Composition : on double le résultat de la somme.
        TriFunction<Integer, Integer, Integer, Integer> sommeDoublee =
            somme.andThen(n -> n * 2);

        System.out.println("Somme : " + somme.apply(1, 2, 3));              // 6
        System.out.println("Somme doublée : " + sommeDoublee.apply(1, 2, 3)); // 12
    }
}