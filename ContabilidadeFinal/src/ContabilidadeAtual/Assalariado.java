

package ContabilidadeAtual;

public class Assalariado extends Empregado { //a classe Assalariado herda atributos e métodos da classe Empregado
    
    private double horasExtras;

    public Assalariado(String nome, String sobrenome, int numIdentidade, double horasExtras) {
        super(nome, sobrenome, numIdentidade);
        this.horasExtras = horasExtras;
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(double horasExtras) {
        this.horasExtras = horasExtras;
    }
    
    @Override
    public double getValorAPagar(int diaPagto, int mesPagto) {
        return Passivo.SALARIO + (horasExtras * Passivo.HORA);
        /* Funcionários assalariados – recebem salários fixos quando não ultrapassam 40 horas por semana. 
            Quando isso ocorre, recebem o salário, mais as horas-extras trabalhadas; */
    }
    
}
