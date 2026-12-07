package Tp.ex;

/**
 * Interface fonctionnelle : elle ne contient qu'UNE SEULE méthode abstraite.
 * C'est cette condition qui permet de l'implémenter avec une lambda.
 */
@FunctionalInterface // Annotation facultative, mais le compilateur vérifie la règle
                     // "une seule méthode abstraite" et signale une erreur sinon.
public interface Calculateur {

    // Méthode abstraite unique : prend deux entiers, retourne un entier.
    int calculer(int a, int b);
}