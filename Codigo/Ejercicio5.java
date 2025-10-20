import java.util.Scanner;

public class Ejercicio5 {
public static void main(String args[]){
    int num1 = 0, num2 = 0;
    
    Scanner in = new Scanner(System.in);
    System.out.println("Dame un numero. ");
    num1 = in.nextInt();

    for(int i = 0 ; i <= num1; i++){
        
        System.out.println(+ i);
        num2 = i + num2;
        
    }
   System.out.println("\nLa suma de todos los numero son: " + num2);
 }
}