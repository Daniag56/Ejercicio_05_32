import java.util.Scanner;

public class Ejercicio32 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce un número entero positivo: ");
            long numero = sc.nextLong();
            
            long copia = numero;
            long divisor = 1;
            
            
            while (copia >= 10) {
                copia /= 10;
                divisor *= 10;
            }
            int sumaPares = 0;
            System.out.print("Dígitos pares: ");
            
            while (divisor > 0) {
                int digito = (int)(numero / divisor);
                if (digito % 2 == 0) {
                    System.out.print(digito + " ");
                    sumaPares += digito;
                }
                numero %= divisor;
                divisor /= 10;
            }
            
            System.out.println("\nSuma de los dígitos pares: " + sumaPares);
            sc.close();
        }
    }
}
    
