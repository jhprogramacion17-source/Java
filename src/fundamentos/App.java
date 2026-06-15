package fundamentos;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // tipos de datos primitivos
        final double PI = 3.13159; // constante, no se puede modificar su valor 
        String nombre; // tipo de dato primitivo para texto
        int edad; // tipo de dato primitivo para números enteros
        char sexo; //   tipo de dato primitivo para un solo carácter
        float peso; // tipo de dato primitivo para números decimales de precisión simple
        double promedio; // tipo de dato primitivo para números decimales de precisión doble
        boolean esEstudiante; // tipo de dato primitivo para valores booleanos (true o false)

        //entrada de datos por consola
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        nombre = scanner.nextLine(); // lee una línea de texto
        System.out.print("Ingrese su edad: ");  
        edad = scanner.nextInt(); // lee un número entero   
        System.out.print("Ingrese su sexo (M/F): ");
        sexo = scanner.next().charAt(0); // lee un solo carácter    
        System.out.print("Ingrese su peso: ");
        peso = scanner.nextFloat(); // lee un número decimal de precisión simple
        System.out.print("Ingrese su promedio: ");
        promedio = scanner.nextDouble(); // lee un número decimal de precisión doble
        System.out.print("¿Es estudiante? (true/false): "); 
        esEstudiante = scanner.nextBoolean(); // lee un valor booleano
        
        // salida de datos por consola
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);    
        System.out.println("Sexo: " + sexo);
        System.out.println("Peso: " + peso);
        System.out.println("Promedio: " + promedio);
        System.out.println("Es estudiante: " + esEstudiante);
        System.out.println("PI: " + PI);
        
        // cerrar el scanner para liberar recursos
        scanner.close();
    }
}
