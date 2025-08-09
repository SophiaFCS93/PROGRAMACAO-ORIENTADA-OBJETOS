
package principal_supernosso;

import java.util.ArrayList;
import java.util.List;


public class Estoque {
    private List<ItemDeProduto> listaItemDeProduto = new ArrayList<>();

    public Estoque() {
    }

    public List<ItemDeProduto> getListaItemDeProduto() {
        return listaItemDeProduto;
    }

    public void setListaItemDeProduto(List<ItemDeProduto> listaItemDeProduto) {
        this.listaItemDeProduto = listaItemDeProduto;
    }
    
    public void adicionaItemDeProduto (ItemDeProduto itemDeProduto){
        listaItemDeProduto.add(itemDeProduto);
    }
    
    public boolean buscaProdutoPorCodigo (int codigo){
        for (ItemDeProduto item:this.listaItemDeProduto){ // for each aprimorado
            if (item.getProduto().getCodigo()== codigo){
                return true;
            }
        
        }
        return false;
    }
    
    public boolean buscaProdutoPorQuantidade (int quantidade, int codigo){
        for (ItemDeProduto item:this.listaItemDeProduto){ // for each aprimorado
            if (item.getProduto().getCodigo()== codigo && item.getQuantidade() >= quantidade){
                return true;
            }
        
        }
        return false;
    }
    
    public Produto buscarProdutoDoEstoque (int codigo){
        for (ItemDeProduto item:this.listaItemDeProduto){ // for each aprimorado
            if (item.getProduto().getCodigo()== codigo){
                return item.getProduto();
            }
        
        }
        return null;
    }
   
    
    
    
}
