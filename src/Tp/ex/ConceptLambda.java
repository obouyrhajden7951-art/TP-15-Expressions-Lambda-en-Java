package Tp.ex;

import java.util.function.Supplier;

/**
 * Vérifie que l'environnement supporte les lambdas (Java 8+).
 * Aucune sortie attendue : s'il n'y a pas d'erreur de compilation, c'est réussi.
 */
public class ConceptLambda {
    public static void main(String[] args) {
        // Supplier<String> est une interface fonctionnelle : une seule méthode get().
        // La lambda "() -> "Lambda OK"" n'a aucun paramètre (parenthèses vides)
        // et retourne directement une valeur (expression unique, pas besoin de return).
        Supplier<String> test = () -> "Lambda OK";

        // Si ce fichier compile, votre JDK supporte les lambdas.
        // Décommentez la ligne suivante pour afficher le résultat :
        // System.out.println(test.get());
    }
}
