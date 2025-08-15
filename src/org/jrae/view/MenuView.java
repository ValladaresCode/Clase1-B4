package org.jrae.view;

import java.util.Scanner;
import org.jrae.controller.MenuController;
public class MenuView {
    Scanner scanner = new Scanner(System.in);
    MenuController menu = new MenuController();

    public void Menu() {
        int ejercicio;
        do {

            System.out.println("Ingresar numero de ejercicio deseado:");
            System.out.println("1. Numero par o Impar");
            System.out.println("2. Numero Primo o no");
            System.out.println("3. Adivina el numero Random");
            System.out.println("4. Convertir grados C<->F");
            System.out.println("5. Salir del programa");
            ejercicio = scanner.nextInt();
            switch (ejercicio){
                case 1:
                    menu.ParImpar();
                    break;
                case 2:
                    menu.Primo();
                    break;
                case 3:
                    menu.Random();
                    break;
                case 4:
                    menu.Grados();
                    break;
                case 5:
                    System.out.println("saliendo del programa");
                    break;
                default:
                    System.out.println("Ejercicio invalido");
            }
        }while(ejercicio != 5);
    }

}
