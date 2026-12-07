package Tp.ex;

import java.util.function.Function;

/**
 * Interface fonctionnelle à TROIS paramètres (Java ne la fournit pas).
 * @param <A> type du 1er paramètre
 * @param <B> type du 2e paramètre
 * @param <C> type du 3e paramètre
 * @param <R> type du résultat
 */
@FunctionalInterface
public interface TriFunction<A, B, C, R> {

    // Méthode abstraite unique.
    R apply(A a, B b, C c);

    // Méthode par défaut (n'empêche pas l'interface d'être fonctionnelle) :
    // applique cette fonction, puis "after" sur le résultat.
    default <V> TriFunction<A, B, C, V> andThen(Function<? super R, ? extends V> after) {
        return (a, b, c) -> after.apply(this.apply(a, b, c));
    }
}