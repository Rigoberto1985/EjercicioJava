public class Ejercicio7 {
public static void main(String args[]){

    int div = 0, num1 = 0;

    for(int i = 0; i <= 100; i++){
        div = i % 2;
        if(div == 0){
           
            System.out.println(+ i);
            num1++;
        }
    }
    System.out.println("total de numeros pares del 1 al 100 son. "+ num1);
  }
    
}
