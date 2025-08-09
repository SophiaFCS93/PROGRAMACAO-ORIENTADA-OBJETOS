
package ContabilidadeAtual;

public class Terceirizado extends Empregado {
    //a classe Terceirizado herda atributos e métodos da classe Empregado
    
    private double horasTrabalhadas;

    public Terceirizado(String nome, String sobrenome, int numIdentidade, double horasExtras) {
        super(nome, sobrenome, numIdentidade);
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
    
    @Override
    public double getValorAPagar (int diaPagto, int mesPagto){
        return Passivo.HORA;
        //Funcionários que trabalham por hora (terceirizados) – são pagos por hora trabalhada;
    }
    
}