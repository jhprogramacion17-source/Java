
package ejercicios;

//Pedir el radio de un círculo y calcular su área. A=PI*r^2.

import javax.swing.JOptionPane;

public class ejercicio_2 {
    public static void main (String [] args){
        double Area, radio;
        final double PI = Math.PI;
        radio = Double.parseDouble(JOptionPane.showInputDialog("Digite el area: "));
        Area = PI * Math.pow(radio, PI);
        JOptionPane.showMessageDialog(null, "el area del cirulo es: " + Math.round(Area));

    

    }
}
