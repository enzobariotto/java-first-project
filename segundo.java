package segundoexercíciojava2702;
import java.util.Scanner;
public class SegundoExercícioJava2702 {
    public static void main(String[] args) {
       
        Scanner dados = new Scanner(System.in);
        System.out.println("Qual a renda mensal da sua empresa? ");
        float renda = dados.nextFloat();
         
          System.out.println("Qual o total de dívidas mensais da sua empresa? ");
          float divida = dados.nextFloat();
         
          float comprometimento = (divida/renda)*100;
         
          if(comprometimento<=30){
            System.out.printf("O comprometimento da empresa é: %1f%%\n", comprometimento);
            System.out.println("O risco é BAIXO!");
          }else if(comprometimento>30 && comprometimento<=50){
            System.out.printf("O comprometimento da empresa é: %1f%%\n", comprometimento);
            System.out.println("O risco é MÉDIO!");
          }      
          else{
            System.out.printf("O comprometimento da empresa é: %1f%%\n", comprometimento);
            System.out.println("O risco é ALTO!");
    }    
    }
    }
