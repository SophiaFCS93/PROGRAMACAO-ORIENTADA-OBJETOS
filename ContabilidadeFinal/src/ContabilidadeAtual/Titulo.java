

package ContabilidadeAtual;

public class Titulo extends Conta {
    //a classe Titulo herda atributos e métodos da classe Conta

    public Titulo(int dia, int mes, double valor) {
        super(dia, mes, valor);
    }

    @Override
    //faturas Títulos – cujo valor será acrescido de 10% de multa quando pagas após o vencimento
    // PAra contas atrasadas consideramos: o dia é maior que o dia de vencimento? o mês é maior que o mês de pagamento?
    public double getValorAPagar(int diaPagto, int mesPagto) {
        if (((diaPagto > diaVencimento) && (mesPagto == mesVencimento)) || ((mesPagto > mesVencimento))){
            valor += valor*0.1;
        }
        return valor;
    }
    
}
