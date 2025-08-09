
package principal_SophiaSilva;

public class Cliente {
    private String nome;
    //private contato? talvez fosse interessante. Se tiver tempo, fazer.
    
    //METODO CONSTRUTOR
    public Cliente(String nome) {
        this.nome = nome;
    }

    //METODOS GET E SET
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}