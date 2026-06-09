/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoramatematica;

/**
 *
 * @author elvis
 */
import java.util.Scanner;

public class CalculadoraMatematica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int usuario = 0;
        double operacion = 0;

        Scanner entrada = new Scanner(System.in);
        procesoMatematico calculo = new procesoMatematico();

        System.out.println("===== CALCULADORA MATEMÁTICA =====");
        System.out.println("1. Ingresar números ");
        System.out.println("2. Sumar");
        System.out.println("3. Restar");
        System.out.println("4. Multiplicar");
        System.out.println("5. Dividir");
        System.out.println("0. Salir ");
        System.out.println("===== usuario escribe === ");

        do {

            System.out.print("ingrese la opcion: ");
            usuario = entrada.nextInt();

            switch (usuario) {

                case 1 -> {
                    System.out.print("ingrese el primer numero: ");
                    calculo.setNumero1(entrada.nextDouble());
                    System.out.print("ingrese el segundo numero: ");
                    calculo.setNumero2(entrada.nextDouble());
                    break;
                }
                case 2 -> {
                    System.out.println("la suma es: " + calculo.suma());

                    break;
                }
                case 3 -> {
                    System.out.println("la resta es: " + calculo.resta());
                    break;
                }

                case 4 -> {
                    System.out.println("la multiplicacion es: " + calculo.multiplicacion());
                    break;
                }

                case 5 -> {
                    if (calculo.getNumero2() == 0) {
                        System.out.println("no se puede");

                    } else {
                        System.out.println("la division es: " + calculo.division());
                    }
                    break;
                }

                case 0 -> {
                    System.out.println("Saliste del progama");
                }

            }
        } while (usuario != 0);
    }

}
    

        
       
