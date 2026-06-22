//Pedir los coeficientes de una ecuación se 2º grado, y muestre sus soluciones reales. Si no existen, debe indicarlo.

package ejercicios;

import java.util.Scanner;

public class ejercicio_1 {
    public static void main(String [] args){
        int a, b, c;
        int discriminante;
        double x1, x2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el coeficiente a: ");
        a = sc.nextInt();
        System.out.println("Ingrese el coeficiente b: ");
        b = sc.nextInt();
        System.out.println("Ingrese el coeficiente c: ");
        c = sc.nextInt();

        // Calcular el discriminante para observar si existen soluciones reales
        discriminante = b * b - 4 * a * c;

        if(discriminante > 0){
            x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            System.out.println("Las soluciones reales son: x1 = " + x1 + " y x2 = " + x2);
        } else {
            System.out.println("No existen soluciones reales.");
        }

        sc.close();
    }

}
