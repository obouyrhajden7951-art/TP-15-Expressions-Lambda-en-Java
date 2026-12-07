package Tp.ex;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;

public class CaptureLambda {
    public static void main(String[] args) {

        // Variable locale "effectivement finale" : initialisée une fois, jamais modifiée.
        // (Pas besoin d'écrire "final", le compilateur le déduit.)
        int multiplicateur = 5;

        // La lambda "capture" multiplicateur : elle en garde une copie de la valeur.
        IntUnaryOperator multiplier = n -> n * multiplicateur;
        System.out.println("10 * 5 = " + multiplier.applyAsInt(10)); // 50

        // Si on modifiait multiplicateur (même après la lambda), erreur de compilation :
        // multiplicateur = 10; // "local variables referenced from a lambda
        //                      //  expression must be final or effectively final"

        // --- Contourner la restriction avec un objet mutable ---
        // La RÉFÉRENCE vers l'objet reste finale, mais son contenu peut changer.
        AtomicInteger compteur = new AtomicInteger(0);

        Runnable incrementer = () -> compteur.incrementAndGet(); // autorisé !

        incrementer.run();
        incrementer.run();
        incrementer.run();
        System.out.println("Compteur : " + compteur.get()); // 3

        // Autre contournement : tableau de taille 1.
        int[] total = {0};
        Runnable ajouter = () -> total[0] += 10;
        ajouter.run();
        System.out.println("Total : " + total[0]); // 10
    }
}