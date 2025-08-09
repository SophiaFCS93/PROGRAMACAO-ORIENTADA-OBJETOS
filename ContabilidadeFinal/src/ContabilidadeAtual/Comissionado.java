

package ContabilidadeAtual;

public class Comissionado extends Empregado {
    //a classe Comissionado herda atributos e métodos da classe Empregado
    
    private double valorTotalVenda;

    public Comissionado(String nome, String sobrenome, int numIdentidade, double horasExtras) {
        super(nome, sobrenome, numIdentidade);
        this.valorTotalVenda = valorTotalVenda;
    }

    public double getValorVenda() {
        return valorTotalVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorTotalVenda = valorVenda;
    }
    
    @Override
    public double getValorAPagar (int diaPagto, int mesPagto){
        double valorTotalVenda = 2050; //valor para teste
        return valorTotalVenda*0.06; 
        //Funcionários comissionados – recebem 6% sobre suas vendas;
        
    }
}