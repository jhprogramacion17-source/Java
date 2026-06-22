package ejercicios;

import javax.swing.JOptionPane;

//Pedir el radio de una circunferencia y calcular su longitud.


public class ejercicio_3 {
    public static void main(String [] args){
        double radio, longitud;
        final Double PI = Math.PI;
        radio = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el radio: "));
        longitud = 2 * PI * radio;

        JOptionPane.showMessageDialog(null, "La longitud del circulo es: " + Math.round(longitud));
    }
}
