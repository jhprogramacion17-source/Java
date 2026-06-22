package fundamentos;
import java.util.Scanner;

public class operadoresAritmeticos {
    public static void main(String[] args){
        int a;
        int b;

        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa primer numero: ");
        a = sc.nextInt();
        System.out.println("Ingresa segundo numero: ");
        b = sc.nextInt();

        int suma = a + b; // suma de a y b
        int resta = a - b; // resta de a y b    
        int multiplicacion = a * b; // multiplicación de a y b      
        int division = a / b; // división de a entre b
        int modulo = a % b; // módulo de a entre b (resto de la división)
        System.out.println("Suma: " + suma);    
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División: " + division);
        System.out.println("Módulo: " + modulo);
        sc.close();
    }

}
