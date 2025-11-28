package Ejercicio4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
int precio;
int subtotal;
        System.out.println("-----------Bienvenido----------");
        Scanner scanner =new Scanner(System.in);
        System.out.println("Ingrese la prenda");
        String TipoPrenda=scanner.nextLine().toUpperCase();
        System.out.println("Indique la cantidad");
        int cantidad=scanner.nextInt();
        switch (TipoPrenda){
            case "CAMISA":
                 precio=30000;
                 subtotal=precio*cantidad;
                if(TipoPrenda.equals("CAMISA") && cantidad>5){
                   int descuento=(cantidad*15)/100;
                   int resultado=subtotal-descuento;
                    System.out.println("el precio es de: "+resultado);
                }else{
                    System.out.println("Su total es de precio "+ subtotal);
                }
                break;
            case "PANTALON":
                 precio=50000;
                 subtotal=precio*cantidad;
                if(TipoPrenda.equals("PANTALON") && cantidad>5){
                    int descuento=(cantidad*15)/100;
                    int resultado=subtotal-descuento;
                    System.out.println("el precio es de: "+resultado);
                }else{
                    System.out.println("Su total es de precio "+ precio);
                }
                break;
            case "CHAQUETA":
                precio=80000;
                subtotal=precio*cantidad;
                if(TipoPrenda.equals("PANTALON") && cantidad>5){
                    int descuento=(cantidad*15)/100;
                    int resultado=subtotal-descuento;
                    System.out.println("el precio es de: "+resultado);
                }else{
                    System.out.println("Su total es de precio "+ precio);
                }
                break;
        }

    }
}