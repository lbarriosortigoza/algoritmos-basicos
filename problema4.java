import java.util.Scanner;

public class problema4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la cédula inicialmente
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        // Número entero positivo
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        
        // Guardamos una copia para el bucle y creamos la variable acumuladora
        int numeroTemporal = numero;
        int sumaDigitos = 0;
        
        // Extraer y sumar cada dígito
        while (numeroTemporal > 0) {
            int ultimoDigito = numeroTemporal % 10; // Extrae el último número (ej: de 4826 saca el 6)
            sumaDigitos += ultimoDigito;             // Lo suma al total
            numeroTemporal = numeroTemporal / 10;   // Achica el número (ej: 4826 pasa a ser 482)
        }
        
        // Mostrar el resultado esperado
        System.out.println("La suma de los dígitos es: " + sumaDigitos);
        
        scanner.close();
    }
}