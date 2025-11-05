/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraApp;

import java.util.Scanner;

/**
 *
 * @author ecapi
 */
public class calculadoraApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        while (true) {            

            System.out.println("**** Aplicacion calculadora ****");
            //Mostramos el menu
            mostrarMenu();
            try{
            var operacion = Integer.parseInt(consola.nextLine());
            //Revisar que este dentro de las opciones mencionadas
            if (operacion >= 1 && operacion <=4) {
                //Ejecutamos la operacion deseada
                ejecutarOperacion(operacion, consola);
                
            }
            else if(operacion ==5){
                System.out.println("Hasta pronto...");
                break;
            }
            else{
                System.out.println("Opcion erronea: " + operacion);
            }
            //Imprimimos un salto antes de repetir el ciclo
                System.out.println();
        } catch(Exception e){
            System.out.println("Ocurrio un error: " + e.getMessage());
        }
    }//fin while
    }
    
    private static void mostrarMenu(){
        //Mostramos el menu
            System.out.println("""
                               1. Suma
                               2. Resta 
                               3. Multiplicacion
                               4. Division
                               5. Salir
                               """);
            System.out.print("Operacion a realizar: ");
    }
    private static void ejecutarOperacion(int operacion, Scanner consola){
        System.out.print("Proporciona valor operando1: ");
        var operando1 = Double.parseDouble(consola.nextLine());
        System.out.print("Proporciona valor operando2: ");
        var operando2 = Double.parseDouble(consola.nextLine());
        double
                resultado;
        switch (operacion) {
            case 1 -> {
                resultado = operando1 + operando2;
                System.out.println("Resultado suma: " + resultado);
            }
            case 2 -> {
                resultado = operando1 - operando2;
                System.out.println("Resultado resta: " + resultado);
            }
            case 3 -> {
                resultado = operando1 * operando2;
                System.out.println("Resultado Multiplicacion: " + resultado);
            }
            case 4 -> {
                resultado = operando1 / operando2;
                System.out.println("Resultado Division: " + resultado);
            }
            default -> {
                System.out.println("Opcion erronea: " + operacion);
            }
        }
    }
}
