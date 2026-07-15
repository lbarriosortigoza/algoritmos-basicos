import java.util.Scanner;

public class problema5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la cédula inicialmente
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        // Ingresar número
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        
        // Determinar si es primo
        boolean esPrimo = true;
        
        // Un número menor o igual a 1 no es primo
        if (numero <= 1) {
            esPrimo = false;
        } else {
            // Comprobamos divisores desde 2 hasta la mitad del número
            for (int i = 2; i <= numero / 2; i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break; // Si encontramos un divisor, ya no es primo
                }
            }
        }
        
        // 4. Mostrar el resultado
        if (esPrimo) {
            System.out.println(numero + " es un número primo");
        } else {
            System.out.println(numero + " no es un número primo");
        }
        
        scanner.close();
    }
}