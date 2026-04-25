/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pc1;
import java.util.Scanner;
/**
 *ESCRIBIR UN PROGRAMA EN JAVA QUE LEA LAS HORAS, MINUTOS Y SEGUNDOS 
 * INDIVIDUALMENTE,Y CALCULE QUÉ HORA SERÍA EN EL SIGUIENTE SEGUNDO
 * @author Mathias
 */
public class ejercicio1 {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner let = new Scanner(System.in);
        System.out.println("Ingrese HORAS:");
        int horas = let.nextInt();
        System.out.println("Ingrese MINUTOS:");
        int minutos = let.nextInt();
        System.out.println("Ingrese SEGUNDOS:");
        int segundos = let.nextInt();
        if(segundos==59){
        segundos = 0;
        minutos+=1;}
        if (minutos==60){
        minutos = 0;
        horas +=1;}
        if (horas==24){
        horas =0;}
        System.out.println(horas+":"+minutos+":"+segundos);
    }
    
}
