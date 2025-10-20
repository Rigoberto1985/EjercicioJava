import java.util.Scanner;
public class Ejercicio3 {

    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int num1 = 0;
        int div = 0;

        System.out.println("Dame un numero: ");
        num1 = in.nextInt();
        div = num1 % 2;

        if (div == 0) {
            System.out.println("El numero " + num1 + " es Par. ");
        } else{
            System.out.println("El numero " + num1 + " es Impar. ");
        }

        if (num1 > 0) {
            System.out.println("El numero " + num1 + " es Positivo. ");
            
        }else if (num1 < 0) {
            System.out.println("El numero " + num1 + " es Negatico");
            
        }else if (num1 == 0) {
            System.out.println("El numero  es " + num1  );
            
        }


    }
}