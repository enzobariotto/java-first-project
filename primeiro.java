package primeiroexerciciojava2702;
import java.util.Scanner;
public class PrimeiroExercicioJava2702 {


    public static void main(String[] args) {
         Scanner entrada = new Scanner(System.in);
         System.out.print("Digite a porcentagem de uso da cpu: ");
        float usoCpu = entrada.nextFloat();
       
        if( usoCpu <80){
            System.out.printf("O uso da CPU: %2f%%\n", usoCpu);
             System.out.println("Esta em nível crítico!");
             
        }else{
            System.out.printf("O uso da CPU: %2f%%\n", usoCpu);
            System.out.println("O uso da CPU está em nível crítico!");
        }
    }