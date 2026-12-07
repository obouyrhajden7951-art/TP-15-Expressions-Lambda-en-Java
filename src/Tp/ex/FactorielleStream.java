package Tp.ex;

import java.math.BigInteger;
import java.util.stream.LongStream;

public class FactorielleStream {
    public static void main(String[] args) {
        int n = 5;

        // LongStream : on travaille en long pour éviter un débordement dès 13!
        // (avec IntStream, reduce renvoie un int : 13! dépasse déjà la capacité).
        // rangeClosed(1, n) génère 1, 2, ..., n (bornes incluses).
        // reduce(1, (a, b) -> a * b) : identité 1, puis multiplication cumulative.
        long factorielle = LongStream.rangeClosed(1, n).reduce(1L, (a, b) -> a * b);
        System.out.println(n + "! = " + factorielle); // 120

        // Pour de grandes valeurs (au-delà de 20!), utiliser BigInteger.
        int grand = 30;
        BigInteger resultat = LongStream.rangeClosed(1, grand)
            .mapToObj(BigInteger::valueOf)                      // long -> BigInteger
            .reduce(BigInteger.ONE, BigInteger::multiply);      // produit cumulé
        System.out.println(grand + "! = " + resultat);
    }
}
