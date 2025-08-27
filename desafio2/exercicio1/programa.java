import java.util.Locale;
import java.util.Scanner;

public class programa{
   public static void main(String[] args){
      Locale.setDefault(Locale.US);
      Scanner sc = new Scanner(System.in);
      Produto p = new Produto();
      
      System.out.println("Produto: " + p.getProduto() +"\n" +
      "Quantidade no estoque: " + p.getQtdEstoque() +"\n" +
      "Preco: " + p.getPreco() + "\n" +
      "Valor total da quantidade no estoque: "+ p.getValorTotalQtdEstoque());
             
   }
}