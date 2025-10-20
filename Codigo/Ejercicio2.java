import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int num1 = 0;
        int num2 = 0;
        int resultado = 0;
        int parametro = 0;
        
        System.out.println("Selecione la Opcion deciada. ");
        System.out.println("1. La Suma. ");
        System.out.println("2. La Resta. ");
        System.out.println("3. La Multiplicacion. ");
        System.out.println("4. La Divicion. ");
        parametro = in.nextInt();

        switch (parametro) {
            case 1:
                System.out.println("Dame un numero: ");
                num1 = in.nextInt();
                System.out.println("Dame un segundo numero: ");
                num2 = in.nextInt();
                resultado = num1 + num2;
                System.out.println("La Suma de " + num1 + " + " + num2 + " = " + resultado);
                break;

            case 2:
                System.out.println("Dame un numero: ");
                num1 = in.nextInt();
                System.out.println("Dame un segundo numero: ");
                num2 = in.nextInt();
                resultado = num1 - num2;
                System.out.println("La Resta de " + num1 + " - " + num2 + " = " + resultado);        
                break;

            case 3:
                System.out.println("Dame un numero: ");
                num1 = in.nextInt();
                System.out.println("Dame un segundo numero: ");
                num2 = in.nextInt();
                resultado = num1 * num2;
                System.out.println("La Multiplicacion de " + num1 + " * " + num2 + " = " + resultado);
                break;
            case 4:
                System.out.println("Dame un numero: ");
                num1 = in.nextInt();
                System.out.println("Dame un segundo numero: ");
                num2 = in.nextInt();
                resultado = num1 / num2;
                System.out.println("La Divicion de " + num1 + " / " + num2 + " = " + resultado);        
                break;
        
            default:
                break;
        }

    }

}
