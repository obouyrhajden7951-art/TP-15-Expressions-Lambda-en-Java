package Tp.ex;

public class TestLambda {
    public static void main(String[] args) {

        // Lambda d'addition : (paramètres) -> expression
        // Les types de a et b sont déduits de la méthode calculer(int, int).
        Calculateur addition = (a, b) -> a + b;

        // Lambda de multiplication : même interface, comportement différent.
        // C'est tout l'intérêt : on passe un comportement comme une donnée.
        Calculateur multiplication = (a, b) -> a * b;

        // On appelle la méthode de l'interface : cela exécute le corps de la lambda.
        System.out.println("Addition : " + addition.calculer(5, 3));             // 8
        System.out.println("Multiplication : " + multiplication.calculer(5, 3)); // 15
    }
}