import java.util.Scanner;

public class Ejercicio6 {
public static void main(String args[]){
    int num1 = 0, num2 = 0, multi = 0;
    Scanner in = new Scanner(System.in);

    System.out.println("Dame un numero. ");
    num1 = in.nextInt();

    System.out.println("Asta que numero quieres la tabla de multiplicar. ");
    num2 = in.nextInt();

    for(int i = 1; i <= num2; i++ ){
        multi = i * num1;
        System.out.println(+ num1 + " * " + i + " = " + multi);
    
    }


}
    
}
