import java.util.Locale;
import java.util.Scanner;

public class problema2 {
    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        
        // Solicitar la cédula
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        // Solicitar las 3 notas
        System.out.print("Nota 1: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Nota 2: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Nota 3: ");
        double nota3 = scanner.nextDouble();
        
        //Calcular el promedio
        double promedio = (nota1 + nota2 + nota3) / 3.0;
        
        // Mostrar el promedio formateado a 2 decimales
        System.out.printf(Locale.US, "Promedio: %.2f\n", promedio);
        
        // Determinar si aprueba o no (mínimo 6)
        if (promedio >= 6.0) {
            System.out.println("Resultado: Aprobado");
        } else {
            System.out.println("Resultado: Reprobado");
        }
        
        scanner.close();
    }
}