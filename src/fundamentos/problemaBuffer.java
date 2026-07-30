package fundamentos;

import java.util.Scanner;

public class problemaBuffer {
    public static void main(String[] args){

    
    int edad;
    String nombre;
    Scanner sc = new Scanner(System.in);

    System.out.println("Ingrese su edad: ");
    edad = sc.nextInt(); // el buffer de entrada queda con el salto de línea pendiente después de leer el número entero


    System.out.println("Ingrese su nombre: ");
    nombre = sc.nextLine(); // Esto no funciona como se espera debido al problema del buffer con nextInt()

    System.out.println("Edad: " + edad);
    System.out.println("Nombre: " + nombre);

    //¿Por qué ocurre esto?
        // Cuando ingresas tu edad (por ejemplo, 18) y presionas la tecla Enter, nextInt() 
            // captura el número 18 pero deja el carácter de salto de línea (intro/retorno de carro) en el buffer de entrada. Cuando el programa llega a nextLine(), lee inmediatamente ese salto de línea pendiente, dándolo por terminado antes de que puedas escribir tu nombre.
    // La solución:
        // Para solucionarlo, debes limpiar el buffer agregando un sc.nextLine() 
            // adicional justo después de leer el número entero.
        sc.close();
    }

    // Método corregido para evitar el problema del buffer
    public void bufferArreglado(){
        int edad;
        String nombre;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su edad: ");
        edad = sc.nextInt(); // lee el número entero

        sc.nextLine(); // limpia el buffer de entrada, consumiendo el salto de línea pendiente

        System.out.println("Ingrese su nombre: ");
        nombre = sc.nextLine(); // ahora sí funciona correctamente

        System.out.println("Edad: " + edad);
        System.out.println("Nombre: " + nombre);
        sc.close();
    }
}
