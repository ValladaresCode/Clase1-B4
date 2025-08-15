package org.jrae.controller;

import java.util.Random;
import java.util.Scanner;

public class MenuController {
    Scanner scanner = new Scanner(System.in);
    public void ParImpar(){
        int num;
        System.out.println("ingresar un numero para verificar si es par o impar");
        num = scanner.nextInt();
        if (num%2 == 0){
            System.out.println("el numero es Par");
        }else if(num%2 == 1){
            System.out.println("El numero es Impar");
        }
        else{
            System.out.println("el numero es 0");
        }
    }
    public void Primo(){
        int num;
        System.out.println("ingresar un numero para verificar si es primo o no");
        num = scanner.nextInt();
        if (num%2 != 1){
            System.out.println("el numero es Primo");
        }else if(num%2 == 0){
            System.out.println("El numero no es primo");
        }
    }
    public void Random(){
        Random rd = new Random();
        int num;
        int numRandom = rd.nextInt(10)+1;
        System.out.println("Ingresar 1 numero del 1-10");
        num = scanner.nextInt();
        if (numRandom == num){
            System.out.println("Felicidades el numero es "+numRandom);
        }else {
            System.out.println("El numero era "+numRandom+", suerte para la proxima");
        }
    }

    public void Grados(){
        int tipoGrado;
        double grado;
        System.out.println("ingresar un grado deseado a convertir (Solo el numero)");
        grado = scanner.nextDouble();
        System.out.println("ingresar el tipo de grado deseado ");
        System.out.println("1. C a F");
        System.out.println("2. F a C");
        tipoGrado = scanner.nextInt();
        if (tipoGrado == 1){
            grado = (grado-32)*5/9;
            System.out.println("El grado a F es: "+grado);
        }else if (tipoGrado == 2){
            grado = (grado*9/5) + 32;
            System.out.println("El grado a C es: "+grado);
        }

    }

}
