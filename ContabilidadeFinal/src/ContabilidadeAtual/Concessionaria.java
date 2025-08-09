

package ContabilidadeAtual;

public class Concessionaria extends Conta {
    //a classe Concessionarioa herda atributos e métodos da classe Conta
    
    public Concessionaria(){
        super(0,0,0);
    }

    public Concessionaria(int dia, int mes, double valor) {
        super(dia, mes, valor);
    }
    

    @Override
    public double getValorAPagar(int diaPagto, int mesPagto) {
        return valor;
    }
    
    
}
