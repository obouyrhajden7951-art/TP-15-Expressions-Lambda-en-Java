package Tp.ex;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

public class ExceptionsLambda {

    // Interface fonctionnelle qui AUTORISE une exception vérifiée.
    @FunctionalInterface
    interface FonctionRisquee<T, R> {
        R appliquer(T t) throws Exception;
    }

    // Wrapper (stratégie 2) : transforme une FonctionRisquee en Function normale.
    // L'exception vérifiée est convertie en exception non vérifiée (RuntimeException).
    static <T, R> Function<T, R> sans(FonctionRisquee<T, R> f) {
        return t -> {
            try {
                return f.appliquer(t);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    public static void main(String[] args) {

        // Stratégie 1 : try-catch directement dans le corps de la lambda.
        // Function.apply() ne déclare pas "throws IOException", donc on doit l'attraper ici.
        Function<Path, String> lireFichier = path -> {
            try {
                return Files.readString(path); // Java 11+
                // Java 8 : return new String(Files.readAllBytes(path));
            } catch (IOException e) {
                return "Erreur : " + e.getMessage();
            }
        };

        // Test avec un fichier inexistant : l'exception est gérée, pas de plantage.
        System.out.println(lireFichier.apply(Path.of("fichier_inexistant.txt")));

        // Stratégie 2 : le wrapper.
        Function<Path, String> lireAvecWrapper = sans(Files::readString);
        try {
            lireAvecWrapper.apply(Path.of("fichier_inexistant.txt"));
        } catch (RuntimeException e) {
            System.out.println("Exception capturée : " + e.getCause().getClass().getSimpleName());
        }
    }
}
