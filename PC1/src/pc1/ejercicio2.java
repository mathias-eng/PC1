/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pc1;
import java.util.Scanner;
/**
 *UNA EMPRESA DESEA CALCULAR EL SUELDO NETO SEMANAL DE SUS TRABAJADORES
 *EN BASE A SUS HORAS LABORALES Y SU TARIFA POR HORA. EL PROGRAMA DEBE 
 *SOLICITAR POR CONSOLA LA TARIFA POR HORA Y LA CANTIDAD DE HORAS TRABAJADAS.
 *
 * TODA HORA TRABAJADA POR ENCIMA DE LAS 40 HORAS SE CONSIDERA HORA EXTRA Y SE 
 * PAGA CON UN 50% DE RECARGA (ES DECIR 1.5 VECES LA TARIA NORMAL)
 * 
 * SI EL SUELDO TOTAL CALCULADO SUPERA LOS 1500 SOLES, EL TRABAJOR RECIBE UN BONO 
 * ADICIONAL DE 100 SOLES.  
 * 
 * UTILIZAR:
 * PRINTF Y, IF Y ELSE
 */
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner let = new Scanner(System.in);
        System.out.println("Ingrese horas trabajadas:");
        int horasT = let.nextInt();
        System.out.println("Ingrese su tarifa por hora:");
        double tarifa = let.nextDouble();
        double sueldobase = tarifa * horasT;
        double horasextra;
        if (horasT>40){
            horasextra = (horasT-40) * 1.5 * tarifa;
        } else {
            horasextra =0;}
        double sueldoTotal = horasextra + sueldobase;
        int bono;
        if (sueldoTotal>1500){
            bono =100;
        }   else{
        bono =0;}
        double SueldototalFinal = sueldoTotal + bono;
        System.out.println("--- BOLETA DE PAGO ---");
        System.out.println("Sueldo base: "+sueldobase);
        System.out.println("Sueldo de horas extra: "+horasextra);
        System.out.println("Bonificacion :"+bono);
        System.out.println("Sueldo total: "+SueldototalFinal);
    }
}
