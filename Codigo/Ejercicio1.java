import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] agrs){
        
        Scanner in = new Scanner(System.in);
        String nombre = "";
        int edad = 0;
        int num = 2025;
        
        System.out.println("¿Dame tu nombre? ");
        nombre = in.nextLine();
        System.out.println("Dame tu Edad: ");
        edad = in.nextInt();
        num = num - edad;
        System.out.println("Hola " + nombre + " Tienes " + edad + " de Años. !Bienvenido a Java!" );
        System.out.println("Naciste en el años " + num);
    }
    
}
