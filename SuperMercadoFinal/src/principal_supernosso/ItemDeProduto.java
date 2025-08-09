

package principal_supernosso;


public class ItemDeProduto {
    private int quantidade;
    private double precoTotal;
    private Produto produto;
    
    public ItemDeProduto (int quantidade, double precoTotal, Produto produto){
        this.quantidade = quantidade;
        this.precoTotal = precoTotal;
        this.produto = produto;
        
    }
    
    public int getQuantidade(){
        return this.quantidade;
    }
    
    public void setQuantidade (int quantidade){
        this.quantidade = quantidade;
    } 
    
    public double getPrecoTotal(){
        return this.precoTotal;
    }
    
    public void setPrecoTotal (double precoTotal){
        this.precoTotal = precoTotal;
    }
    
    public Produto getProduto (){
        return this.produto;
    }
    
    public void setProduto (Produto produto) {
    
        this.produto = produto;
    }
    
}
