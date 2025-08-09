

package ContabilidadeAtual;

public class AssalariadoComissionado extends Comissionado {
    //a classe AssalariadoComissionado herda atributos e métodos da classe Comissionado
    
    private double percentualBonus;

    public AssalariadoComissionado(double percentualBonus, String nome, String sobrenome, int numIdentidade, double horasExtras) {
        super(nome, sobrenome, numIdentidade, horasExtras);
        this.percentualBonus = percentualBonus;
    }

    public double getPercentualBonus() {
        return percentualBonus;
    }

    public void setPercentualBonus(double percentualBonus) {
        this.percentualBonus = percentualBonus;
    }
    
    @Override
    public double getValorAPagar(int diaPagto, int mesPagto) {
        double valorTotalVenda = 2050; //valor para teste
        return Passivo.SALARIO*1.1 + (valorTotalVenda*0.06);
        // Funcionários assalariados/comissionados – recebem um salário-base mais uma porcentagem sobre suas vendas – 6%.
        //Para o período salarial atual, a empresa decidiu recompensar os funcionários assalariados/comissionados adicionando 10% aos seus salários-base.
        // 1320 + 10% de recompensa: 1452.00
        // 6% de 2050 = 123
        //valor total do funcionário A/C: 1452+123=1575
    }
    
}
