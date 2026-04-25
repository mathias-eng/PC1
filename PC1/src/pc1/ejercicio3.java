/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pc1;
import java.util.Scanner;
/**Construya un programa que funcione como una calculadora de áreas.  
El programa debe mostrarle al usuario un menú de figuras geométricas para que elija una,
y luego pedirle los datos necesarios para realizar el cálculo matemático correspondiente.

Menú de Opciones:
Área de un Círculo (Fórmula: 3.1416 * radio * radio)

Área de un Cuadrado (Fórmula: lado * lado)

Área de un Triángulo (Fórmula: (base * altura) / 2)

Área de un Rectángulo (Fórmula: base * altura)

Mostrar el menú y solicitar la opción deseada (número del 1 al 4) utilizando Scanner.

Utilizar la estructura switch (ya sea el tradicional o el mejorado con patrones) 
* para procesar la opción elegida.
Dentro de cada "case", solicitar los valores correspondientes (
* radio, lado, base, altura) y hacer el cálculo.

Si el usuario ingresa una opción fuera del rango (ej. 5), el programa 
* debe imprimir un mensaje de error como "Figura inválida".
 *
 * 
 */
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner let = new Scanner(System.in);
        System.out.println("Menu de opciones");
        System.out.println("1. Area de un circulo");
        System.out.println("2. Area de un cuadrado");
        System.out.println("3. Area de un triangulo");
        System.out.println("4. Area de un rectangulo");
        int leer = let.nextInt();
        double area;
        double rspt = 0;
        switch(leer){
                case 1:
                    System.out.println("Ingrese el radio del circulo:");
                    double radio = let.nextDouble();
                    rspt = radio * 3.1416 * radio;
                    break;
                case 2:
                    System.out.println("Ingrese el lado del cuadrado:");
                    double lado = let.nextDouble();
                    rspt = lado * lado;
                    break;
                case 3:
                    System.out.println("Ingrese la altura:");
                    double altura = let.nextDouble();
                    System.out.println("Ingrese la base:");
                    double base = let.nextDouble();
                    rspt = base * altura / 2;
                    break;
                case 4:
                    System.out.println("Ingrese la altura");
                    double alturaR = let.nextDouble();
                    System.out.println("Ingrese la base:");
                    double baseR = let.nextDouble();
                    rspt = baseR * alturaR;
                    break;
        };
        
        System.out.printf("Su area de la figura escogida es: %.2f",rspt);
    }
}
