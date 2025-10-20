import java.util.Scanner;

public class Ejercicio8 {
public static void main(String args[]){
    int num1 = 0, num2 = 0, num3 = 0;
    String palabra1 = "si"; 
    Scanner in = new Scanner(System.in); 
    
        System.out.println("Desea realizar una suma SI entrar y NO para terminar el Programa. ");
        palabra1 = in.nextLine();

      while (palabra1.equalsIgnoreCase("si")){
           System.out.println("Dame un numero. ");
           num1 = in.nextInt();

           System.out.println("Dame un segundo numero. ");
           num2 = in.nextInt();
           num3 = num1 +  num2;
           System.out.println("La suma de " + num1 + " + " + num2 + " = " + num3);
           in.nextLine();
           System.out.println("Desea realizar una suma SI entrar y NO para terminar el Programa. ");
           palabra1 = in.nextLine();

          } 
    
  }    
}
