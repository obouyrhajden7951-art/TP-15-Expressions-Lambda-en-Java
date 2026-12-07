package Tp.ex;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Validation {

    // Vérifie une valeur par rapport à TOUTES les règles (ET logique).
    static boolean estValide(String valeur, List<Predicate<String>> regles) {
        // allMatch : vrai seulement si chaque règle retourne true.
        return regles.stream().allMatch(regle -> regle.test(valeur));
    }

    public static void main(String[] args) {

        // Chaque règle est un Predicate<String> indépendant.
        // Ajouter une règle = ajouter une ligne, sans toucher au reste du code.
        List<Predicate<String>> regles = new ArrayList<>();
        regles.add(email -> email.contains("@"));      // doit contenir un @
        regles.add(email -> email.length() > 5);       // longueur minimale
        regles.add(email -> !email.startsWith("-"));   // ne commence pas par "-"

        String email = "user@example.com";
        System.out.println("Email valide ? " + estValide(email, regles)); // true

        String emailInvalide = "-bad";
        System.out.println("'-bad' valide ? " + estValide(emailInvalide, regles)); // false

        // Bonus : afficher la liste des règles non respectées.
        for (int i = 0; i < regles.size(); i++) {
            if (!regles.get(i).test(emailInvalide)) {
                System.out.println("  Règle n°" + (i + 1) + " non respectée");
            }
        }
    }
}