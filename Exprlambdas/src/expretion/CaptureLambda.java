package expretion;

import java.util.function.IntUnaryOperator;

public class CaptureLambda {
    public static void main(String[] args) {
        int multiplicateur = 10;
        
        // Capture de la variable multiplicateur
        IntUnaryOperator multiplier = n -> n * multiplicateur;
        
        System.out.println("10 * 5 = " + multiplier.applyAsInt(10));

        
    }
}