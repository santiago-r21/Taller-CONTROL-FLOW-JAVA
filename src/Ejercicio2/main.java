package Ejercicio2;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------Bienvenido----------");
        System.out.println("Indique el tipo de animal");
        String tipo=scanner.nextLine().toUpperCase();
        System.out.println("Indique la edad de su peludo");
        int edad=scanner.nextInt();

        switch (tipo){

            case "PERRO":
                System.out.println(" Su mascota necesita un veterinario canino ");
                if(edad>=5){
                    System.out.println("ademas, se recomienda vacunacion adicional");
                }
                break;
            case "GATO":
                System.out.println(" Su mascota necesita un veterinario felino ");
                if(edad>=5){
                    System.out.println("ademas se recomienda vacunacion adicional");
                }
                break;
            case "AVE":
                System.out.println(" Su mascota necesita un veterinario de animales exóticos ");
                break;
            case "OTRO":
                System.out.println(" Su mascota necesita un veterinario general ");
                break;








        }


    }
}