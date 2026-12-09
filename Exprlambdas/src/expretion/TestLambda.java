package expretion;

public class TestLambda {
    public static void main(String[] args) {
        // Lambda pour l'addition
        Calculateur addition = (a, b) -> a + b;
        
        // Lambda pour la multiplication
        Calculateur multiplication = (a, b) -> a * b;
        
        System.out.println("Addition : " + addition.calculer(15, 9));
        System.out.println("Multiplication : " + multiplication.calculer(0, 17));
    }
}
