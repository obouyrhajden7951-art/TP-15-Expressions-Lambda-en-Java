package Tp.ex;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class TypesPrimitifs {
    public static void main(String[] args) {

        // IntPredicate : version de Predicate<Integer> travaillant directement
        // sur le type primitif int. Pas de boxing (int -> Integer),
        // donc moins d'objets créés et de meilleures performances.
        IntPredicate estPositif = n -> n > 0;
        System.out.println("5 est positif ? " + estPositif.test(5));   // true
        System.out.println("-3 est positif ? " + estPositif.test(-3)); // false

        // IntUnaryOperator : int -> int (méthode applyAsInt).
        // Équivalent primitif de Function<Integer, Integer>.
        IntUnaryOperator incrementer = n -> n + 1;
        System.out.println("Incrément de 10 : " + incrementer.applyAsInt(10)); // 11
    }
}