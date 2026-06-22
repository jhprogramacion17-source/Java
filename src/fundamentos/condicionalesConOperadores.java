package fundamentos;

import java.util.Scanner;

public class condicionalesConOperadores {
    static double precio;
    static boolean cupon = true; // supongamos que el cliente tiene cupon de descuento
    static boolean aplicaDescuento;
    static double descuentoBlack = 0.20;
    static double descuentoGold = 0.15;
    static double descuentoSilver = 0.10;
    static double precioFinal;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Ingrese el precio del producto: ");
        precio = sc.nextDouble();

        // Evaluar si el descuento se aplica utilizando operadores lógicos
        aplicaDescuento = precio >= 200 && cupon;
        // El descuento se aplica si el precio es mayor a 200 y el cliente
        // tiene un cupón

        if (aplicaDescuento) {
            double precioConDescuento = precio * 0.9; // Aplicar un descuento del 10%
            System.out.println("El precio con descuento es: " + precioConDescuento);
        } else {
            System.out.println("No se aplica el descuento. El precio es: " + precio);

        }

        sc.close();

    }

    public void ejemploDescuentoSegunPrecio() {
        System.out.println("ingrese el precio del producto: ");
        precio = sc.nextDouble();

        if (precio >= 500) {
            precioFinal = precio * (1 - descuentoBlack); // Aplicar descuento del 20% para productos de 500 o más
            System.out.println("El precio con descuento Black es: " + precioFinal);

        } else if (precio >= 300) {
            precioFinal = precio * (1 - descuentoGold); // Aplicar descuento del 15% para productos entre 300 y 499
            System.out.println("El precio con descuento Gold es: " + precioFinal);
        } else if (precio >= 150) {
            precioFinal = precio * (1 - descuentoSilver); // Aplicar descuento del 10% para productos menores a 300
            System.out.println("El precio con descuento Silver es: " + precioFinal);
        }else{
            System.out.println("No se aplica ningún descuento. El precio es: " + precio);
        }

    }

}
