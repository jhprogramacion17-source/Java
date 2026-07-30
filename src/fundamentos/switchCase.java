package fundamentos;
import java.util.Scanner;
public class switchCase {
    public static void main( String [] args){
        Multiplicacion m = new Multiplicacion();
        Scanner sc = new Scanner(System.in);
        int num;
        do {
            // 1. Imprime el menú
            System.out.println("\n==================================");
            System.out.println("        MENÚ DE TABLAS");
            System.out.println("==================================");
            System.out.println("1. Ver Tabla del 1");
            System.out.println("2. Ver Tabla del 2");
            System.out.println("3. Ver Tabla del 3");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");

            // 2. Lee la opción (se repite en cada vuelta del bucle)
            num = sc.nextInt();

            // 3. Ejecuta la opción
            switch (num) {
                case 1 -> m.Tabla_del_1();
                case 2 -> m.Tabla_del_2();
                case 3 -> m.Tabla_del_3();
                case 4 -> System.out.println("\n¡Gracias por usar el programa! Saliendo...");
                default -> System.out.println("\n[X] Opción no válida. Por favor, elija entre 1 y 4.");
            }

            // Al terminar la tabla o el mensaje, la ejecución llega aquí 
            // y vuelve a subir automáticamente al do { ... } si num != 4.

        } while (num != 4);
        sc.close();
    }
   
}

class Multiplicacion {

    public void Tabla_del_1(){
        for(int i = 1; i<= 10; i++){
            int m = 1 * i;
            System.out.println("1 x " + i + " = " + m);
        }
    }
    
    public void Tabla_del_2(){
        for(int i = 1; i<= 10; i++){
            int m = 2 * i;
            System.out.println("2 x " + i + " = " + m);
        }
    }

    public void Tabla_del_3(){
        for(int i = 1; i<= 10; i++){
            int m = 3 * i;
            System.out.println("3 x " + i + " = " + m);
        }
    }
}

