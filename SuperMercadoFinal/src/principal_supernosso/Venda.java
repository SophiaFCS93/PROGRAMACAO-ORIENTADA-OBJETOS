
package principal_supernosso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Venda {
    
    private List<ItemDeProduto> produtosVendidos = new ArrayList <>(); // criando uma lista

    public Venda() {
    }

    public List<ItemDeProduto> getProdutosVendidos() {
        return produtosVendidos;
    }

    public void setProdutosVendidos(List<ItemDeProduto> produtosVendidos) {
        this.produtosVendidos = produtosVendidos;
    }
    
    public void adicionaProdutosVendidos(Produto produto , int quantidade){
        double precoTotal = quantidade*produto.getPrecoUnitario();
        ItemDeProduto prodVendido = new ItemDeProduto(quantidade,precoTotal,produto);
        produtosVendidos.add(prodVendido);
     }
   
    public double somaProduto(){
        double total=0;
        for (ItemDeProduto item:produtosVendidos){
            total=total+item.getPrecoTotal();
        }
        return total;
    }
    
}
