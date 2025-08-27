public class Produto{
   private String produto = "TV LED 50 Polegadas";
   private int qtdEstoque = 10;
   private double preco = 1999.00;
   private double valorTotalQtdEstoque = qtdEstoque * preco;
   
   public String getProduto() {
      return produto;     
   }
   public int getQtdEstoque() {
      return qtdEstoque; 
   }
   public double getPreco() {
      return preco; 
   }
   public double getValorTotalQtdEstoque() {
      return valorTotalQtdEstoque; 
   }



}



