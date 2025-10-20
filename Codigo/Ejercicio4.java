import java.util.Scanner;
public class Ejercicio4 {// clase Ejercicio4

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int num1 = 0, num2 = 0, num3 = 0;
        
        System.out.println("Dame un numero: ");
        num1 = in.nextInt();
        System.out.println("Dame el segundo numero: ");
        num2 = in.nextInt();
        System.out.println("Dame el tercer numero: ");
        num3 = in.nextInt();
        
        System.out.println("\nEl numero mayor es: ");
        System.out.println(Math.max (num1, Math.max(num2, num3)));// comparar los numero 
        if (num1 == num2) {// comparamos los el primer numero con el segundo numero
            System.out.println("Son Iguales los numero " + num1);
            
        }else if (num1 == num3) {// se compara el primer numero con el tercer numero
            System.err.println("Son Iguales los numero " + num1);
            
        }else if (num2 == num3) {// se compara el segundo numero con el tercer numero
            System.err.println("Son Iguales los numero " + num2);
            
        }
        
                    
        }

    }
