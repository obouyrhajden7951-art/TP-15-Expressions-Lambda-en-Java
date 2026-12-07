package Tp.ex;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class ReferencesMethodes {

    // Méthode statique utilisée pour illustrer la référence "Classe::methodeStatique".
    static int doubler(int n) {
        return n * 2;
    }

    public static void main(String[] args) {

        // 1) Référence à une méthode STATIQUE : Classe::methodeStatique
        //    Équivalent de la lambda : n -> ReferencesMethodes.doubler(n)
        Function<Integer, Integer> ref1 = ReferencesMethodes::doubler;
        System.out.println("Doubler 7 : " + ref1.apply(7)); // 14

        // 2) Référence à une méthode d'instance d'un TYPE (objet fourni en paramètre) :
        //    String::length est équivalent à s -> s.length()
        //    (le 1er paramètre devient l'objet sur lequel on appelle la méthode)
        Function<String, Integer> longueur = String::length;
        System.out.println("Longueur de 'Alice' : " + longueur.apply("Alice")); // 5

        // 3) Référence à une méthode d'instance d'un OBJET PRÉCIS : objet::methode
        //    Ici l'objet "bonjour" est fixé. La méthode concat(String) est appelée sur lui.
        //    Équivalent de : s -> bonjour.concat(s)
        String bonjour = "Bonjour ";
        Function<String, String> saluer = bonjour::concat;
        System.out.println(saluer.apply("monde")); // Bonjour monde

        // 4) Référence à un CONSTRUCTEUR : Classe::new
        //    Attention : StringBuilder::new produit un StringBuilder (pas un String).
        Function<String, StringBuilder> creerSb = StringBuilder::new;
        System.out.println("SB X: " + creerSb.apply("Test")); // SB : Test

        // Constructeur sans argument -> Supplier
        Supplier<StringBuilder> sbVide = StringBuilder::new;
        System.out.println("SB vide : '" + sbVide.get() + "'");

        // 5) Utilisation typique avec une liste : System.out::println
        List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");
        // Équivalent de : noms.forEach(n -> System.out.println(n));
        noms.forEach(System.out::println);
    }
}