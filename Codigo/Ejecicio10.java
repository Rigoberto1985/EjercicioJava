import java.util.Scanner;

public class Ejecicio10 {
public static void main(String args[]){
    int num1 = 0, num2 = 0, num3 = 0, num4 = 0;
    Scanner in = new Scanner(System.in);

    //System.out.println("1.- Sumar dos numeros. ");
    //System.out.println("2.- Restar . ");
    //System.out.println("3.- Multiplicar . ");
    //System.out.println("4.- Salir. ");
    //num1 = in.nextInt();

do {
     System.out.println("1.- Sumar dos numeros. ");
     System.out.println("2.- Restar . ");
     System.out.println("3.- Multiplicar . ");
     System.out.println("4.- Salir. ");
    num1 = in.nextInt();
    switch (num1) {
        case 1:
        System.out.println("Damen un numero. ");
        num2 = in.nextInt();
        System.out.println("Dame un segundo numero. ");
        num3 = in.nextInt();
        num4 = num2 + num3;
        System.out.println("La suma de "+ num2 + " + " + num3 + " = " + num4 );
            
            break;
    
        case 2:
        System.out.println("Damen un numero. ");
        num2 = in.nextInt();
        System.out.println("Dame un segundo numero. ");
        num3 = in.nextInt();
        num4 = num2 - num3;
        System.out.println("La Resta de "+ num2 + " - " + num3 + " = " + num4 );
            break;
         case 3:
        System.out.println("Damen un numero. ");
        num2 = in.nextInt();
        System.out.println("Dame un segundo numero. ");
        num3 = in.nextInt();
        num4 = num2 * num3;
        System.out.println("La Multitplicacion de "+ num2 + " * " + num3 + " = " + num4 );
            
            break;
            case 4:
            System.out.println("Fin del Programa. ");
        //default:
        //System.out.println("Opcion Incorrecta. ");
    } 
    }while (num1 != 4); 
        
    }
    }
