
package principal_SophiaSilva;


public class Hospedagem {
    private int id;//identidificação/código 
    private Cliente cliente;
    private int quantidadeDias; //trabalhar por temporada/dias hospedados

    //METODO CONSTRUTOR
    public Hospedagem(int id, Cliente cliente, int quantidadeDias) {
        this.id = id;
        this.cliente = cliente;
        this.quantidadeDias = quantidadeDias;
    }
    
    //METODOS GET E SET
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }
       
    //METODO QUE JULGO SER NECESSÁRIO
    //FORMA DE SOMAR E DEVOLVER O VALOR TOTAL DA RESERVA
    public double calcularValorTotal(double valorDiaria) {
        return quantidadeDias * valorDiaria;
    }
}