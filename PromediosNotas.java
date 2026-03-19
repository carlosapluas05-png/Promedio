
package com.mycompany.promediosnotas;

public class PromediosNotas {
public static double calcularPromedio(double nota1, double nota2, double nota3){
double suma = nota1 + nota2 + nota3;
double promedio = suma / 3;
return promedio;
}
    public static void main(String[] args) {
      
        double notaMatematicas = 9.5;
        double notaLenguaje = 8.5;
        double notaEca = 10;
        
        double promedioFinal = calcularPromedio(notaMatematicas, notaLenguaje, notaEca);
        
        System.out.printf("Las notas son: %.1f (Matematicas), %.1f (Lenguaje), %.1f (Eca)%n", notaMatematicas, notaLenguaje, notaEca);
        
        System.out.printf("El promedio final es:%.2f%n",promedioFinal);
    }
}
