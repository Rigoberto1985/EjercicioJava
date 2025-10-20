import java.util.Scanner;

public class Ejercicio9 {
public static void main(String args[]){
    int num2 = 0;

    Scanner in = new Scanner(System.in);
    System.out.println("Dame un numero del 1 al 50. ");
    num2 = in.nextInt();
    System.out.println(num2);

    int num1 = (int)(Math.random()* 50);
    System.out.println("\nEl numero aleatorio es: " + num1);

   if(num2 == num1){
    System.out.print("Felicidades encontraste el numero. " + num1);
   }else{
    System.out.print("Suerte para la otra los numero no son Iguales. " + num1);
   }

 }

}
