package Tp.ex;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Classe simple : nom + âge.
class Personne {
    private final String nom;
    private final int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public int getAge()    { return age; }

    @Override
    public String toString() {
        return nom + " (" + age + ")";
    }
}

public class Comparateur {
    public static void main(String[] args) {

        List<Personne> personnes = Arrays.asList(
            new Personne("Alice", 30),
            new Personne("Bob", 25),
            new Personne("Charlie", 30)
        );

        // comparingInt : critère principal (âge croissant, sans boxing).
        // thenComparing : critère secondaire en cas d'égalité (nom alphabétique).
        Comparator<Personne> comparateur = Comparator
            .comparingInt(Personne::getAge)
            .thenComparing(Personne::getNom);

        personnes.sort(comparateur);
        System.out.println(personnes); // [Bob (25), Alice (30), Charlie (30)]

        // reversed() : inverse l'ordre complet (âge décroissant, puis nom décroissant).
        personnes.sort(comparateur.reversed());
        System.out.println(personnes); // [Charlie (30), Alice (30), Bob (25)]
    }
}