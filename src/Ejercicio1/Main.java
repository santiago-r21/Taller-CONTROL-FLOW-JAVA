package Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
boolean membresia;
double descuento=0;
        System.out.println("-------Bienvenido---------");
        Scanner scanner =new Scanner(System.in);
        System.out.println("Ingrese el valor de su compra");
        double valor = scanner.nextDouble();
        System.out.println("Ingrese el numero de productos");
        int productos = scanner.nextInt();
        scanner.nextLine();
        System.out.println("tiene membresia?");
        String tieneMembresia = scanner.nextLine();

        if(tieneMembresia.equals("si") ){
            membresia=true;
        }else{
            membresia=false;
        }

        if(membresia==true){
            descuento= (valor * 10)/100;
            valor-=descuento;
            if(productos>=10) {
                descuento = (valor * 5) / 100;
                valor -= descuento;
            }
        }else{
            System.out.println("No aplica ningun descuento");
        }
        System.out.println("Su total a pagar es de: " + valor);
    }
}