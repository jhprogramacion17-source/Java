package fundamentos;
import javax.swing.JOptionPane;

public class salidaCuadroDeTexto {

    public static void main(String[] args) {
        String nombre ;
        int edad;
        char sexo; 
        float peso;
        double promedio;
        boolean esEstudiante = false;


        nombre = JOptionPane.showInputDialog("Ingrese su nombre: "); // lee una línea de texto  
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: ")); // lee un número entero
        sexo = JOptionPane.showInputDialog("Ingrese su sexo (M/F): ").charAt(0); // lee un solo carácter
        peso = Float.parseFloat(JOptionPane.showInputDialog("Ingrese su peso: "));
        promedio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su promedio: ")); // lee un número decimal de precisión doble
        esEstudiante = Boolean.parseBoolean(JOptionPane.showInputDialog("¿Es estudiante? (No = false / si = true) ")); // lee un valor booleano

        JOptionPane.showMessageDialog(null, 
        "Nombre: " + nombre 
        + "\nEdad: " + edad 
        + "\nSexo: " + sexo 
        + "\nPeso: " + peso 
        + "\nPromedio: " 
        + promedio + "\nEs estudiante: " 
        + esEstudiante);  

    }
}
