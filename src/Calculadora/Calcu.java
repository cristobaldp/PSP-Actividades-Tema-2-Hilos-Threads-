package Calculadora;

import java.util.Scanner;

public class Calcu {
    void main(){

    Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer numero:");
        int num1 = sc.nextInt();
        System.out.print("Introduce el segundo numero:");
        int num2 = sc.nextInt();


        System.out.print("Introduce la operacion que desees");
        System.out.println("");
        System.out.println("Opcion 1. Suma");
        System.out.println("Opcion 2. Resta");
        System.out.println("Opcion 3. Multiplicacion");
        System.out.println("Opcion 4. Division");
        int eleccion = sc.nextInt();

        OpeMath h1 = new OpeMath(num1,num2,eleccion);
        h1.start();



    }
}
