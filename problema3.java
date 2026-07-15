import java.util.Scanner;

public class problema3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la cédula inicialmente
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        // Solicitar 3 números enteros
        System.out.print("Número 1: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Número 2: ");
        int num2 = scanner.nextInt();
        
        System.out.print("Número 3: ");
        int num3 = scanner.nextInt();
        
        // Comparar los números para encontrar el mayor
        int mayor = num1; // Asumimos al principio que el primero es el mayor
        
        if (num2 > mayor) {
            mayor = num2; // Si el segundo es más grande, actualizamos
        }
        
        if (num3 > mayor) {
            mayor = num3; // Si el tercero es más grande que nuestro mayor actual, actualizamos
        }
        
        // Mostrar el resultado en pantalla
        System.out.println("El mayor es: " + mayor);
        
        scanner.close();
    }
}