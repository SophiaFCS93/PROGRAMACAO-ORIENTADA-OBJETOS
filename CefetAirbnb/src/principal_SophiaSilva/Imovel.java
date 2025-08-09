
package principal_SophiaSilva;


import java.util.ArrayList;
import java.util.List;

public class Imovel {
    private List<Hospedagem> hospedagens; // vetor onde pretendo listar as hospedagens.
    private int id;//identificação/código do imóvel. Exemplo os produtos que criamos no exercicio supermercado.
    private String endereco;// local do imovel a ser alugado
    private double valorDiaria; // valor a ser cobrado 
    
    
    // METODO CONSTRUTOR
    public Imovel(int id, String endereco, double valorDiaria) { 
        this.id = id;
        this.endereco = endereco;
        this.valorDiaria = valorDiaria;
        this.hospedagens = new ArrayList<>();
    }
    
    //MeETODOS GET E SET
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }
    
    public void adicionarHospedagem(Hospedagem hospedagem) {
        hospedagens.add(hospedagem);
    }

    public List<Hospedagem> getHospedagens() {
        return hospedagens;
    }

}