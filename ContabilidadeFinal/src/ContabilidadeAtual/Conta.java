

package ContabilidadeAtual;

//Contas de concessionárias (contas de água, luz, gás, telefone) – cujo valor de pagamento não sofre alterações, ainda que realizado após o vencimento.

public abstract class Conta implements Passivo{ 
// Utilizamos a palavra-chave abstract para impedir que uma classe possa ser instanciada.
//Chamada/referência a interface Passivo
    protected int diaVencimento;
    protected int mesVencimento;
    protected double valor;

    public Conta(int dia, int mes, double valor) {
        this.diaVencimento = dia;
        this.mesVencimento = mes;
        this.valor = valor;
    }
    
    public int getDia() {
        return diaVencimento;
    }

    public void setDia(int dia) {
        this.diaVencimento = dia;
    }

    public int getMes() {
        return mesVencimento;
    }

    public void setMes(int mes) {
        this.mesVencimento = mes;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}