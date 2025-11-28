package Ejercicio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("-------Gracias por venir :D-------");
        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingrese el tipo de vehiculo");
        String tipo= scanner.nextLine().toLowerCase();
        System.out.println("Ingrese la hora de llegada (Formato 24 horas)");
        double hora= scanner.nextDouble();

        if (tipo.equals("auto")){
            int costoCarro=5000;
            if(hora>20){
                int añadido=(costoCarro*20)/100;
                int resultado=costoCarro+añadido;
                System.out.println("El total es de :"+resultado+" recargo incluido");
            }else{
                System.out.println("Su total es de: "+costoCarro);
            }
        } else if (tipo.equals("moto")) {
            int costoMoto = 3000;
            if (hora > 20) {
                int añadido = (costoMoto * 20) / 100;
                int resultado = costoMoto + añadido;
                System.out.println("El total es de :" + resultado+" recargo incluido");
            }else{
                System.out.println("Su total es de: " + costoMoto);
            }

        }else{
            int costoBici=1000;
            if (hora > 20) {
                int añadido = (costoBici * 20) / 100;
                int resultado = costoBici + añadido;
                System.out.println("El total es de :" + resultado+ " recargo incluido");
            }else {
                System.out.println("Su total es de: " + costoBici);
            }

        }

    }
    }