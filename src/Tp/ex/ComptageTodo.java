package Tp.ex;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ComptageTodo {

    // Compte les lignes contenant "TODO" dans un fichier.
    static long compterTodo(Path fichier) {
        // try-with-resources : Files.lines ouvre un flux qu'il FAUT fermer.
        try (Stream<String> lignes = Files.lines(fichier)) {
            return lignes.filter(l -> l.contains("TODO")).count();
        } catch (IOException e) {
            // Lambda/Stream ne permet pas de propager IOException : on la convertit.
            throw new UncheckedIOException(e);
        }
    }

    public static void main(String[] args) {
        // Files.walk parcourt aussi les sous-dossiers (Files.list = un seul niveau).
        try (Stream<Path> fichiers = Files.walk(Path.of("src"))) {

            long totalTodo = fichiers
                .filter(Files::isRegularFile)                 // ignore les dossiers
                .filter(p -> p.toString().endsWith(".java"))  // uniquement les .java
                .mapToLong(ComptageTodo::compterTodo)         // fichier -> nombre de TODO
                .sum();                                       // total

            System.out.println("Total de TODO : " + totalTodo);

        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage()); // ex. dossier "src" absent
        }
    }
}