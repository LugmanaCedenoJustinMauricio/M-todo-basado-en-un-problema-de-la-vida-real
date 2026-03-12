/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package crear.un.método.basado.en.un.problema.de.la.vida.real;

/**
 *
 * @author MARICIO
 */
public class CrearUnMétodoBasadoEnUnProblemaDeLaVidaReal {
    public static double CalcularAreaRectangulo(double base, double altura) {
        double area = base * altura;
        return area;
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double miBase = 5.0;
        double miAltura = 10.0;
        double resultadoFinal = CalcularAreaRectangulo(miBase, miAltura);
        System.out.println("El area del rectangulo es: " + resultadoFinal);
    }
    
}
