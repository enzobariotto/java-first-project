package terceiroexercíciojava2702;
import java.util.Scanner;
public class TerceiroExercícioJava2702 {

    public static void main(String[] args) {
       Scanner dados = new Scanner(System.in);
       System.out.println("Qual o valor total da compra? ");
       float valor = dados.nextFloat();
       
       float frete = (valor>=200) ? 0:25;
       
       float valorFrete = (valor+frete);
       
          System.out.printf("O valor do frete fica:" +frete);
          System.out.printf("\nO valor total da compra é de:%.2f\n", valorFrete);
     
    }
   
}   