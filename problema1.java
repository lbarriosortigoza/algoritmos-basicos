import java.util.Scanner;

public class problema1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la cédula 
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        // Pedir número
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        
        // Determinar si es par o impar
        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " es par");
        } else {
            System.out.println("El número " + numero + " es impar");
        }
        
        scanner.close();
    }
}