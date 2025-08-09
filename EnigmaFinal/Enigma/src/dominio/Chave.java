package dominio;

public class Chave {

    // Atibutos
    private int deslocamento;
    private String[] alfabeto = { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q",
            "r", "s", "t", "u", "v", "w", "x", "y", "z" };

    // metodo construtor da classe
    public Chave(int deslocamento) {
        this.deslocamento = deslocamento;
    }

    // metodos getters e setters
    public int getDeslocamento() {
        return deslocamento;
    }

    public void setDeslocamento(int deslocamento) {
        this.deslocamento = deslocamento;
    }

    public String[] getAlfabeto() {
        return alfabeto;
    }

    public void setAlfabeto(String[] alfabeto) {
        this.alfabeto = alfabeto;
    }

    // metodos necessários
    // há um deslocamento de 3 na atividade, então o B do texto normal se torna E no
    // texto cifrado. --------------  anda pra direita
    public String cifraLetra(String letra) {
        letra = letra.toLowerCase();// passa tudo para minusculo
        String retorno = null;
        for (int i = 0; i < alfabeto.length; i++) { // percorre o vetor alfabeto e troca a letra andando o deslocamento
                                                    // informado
            if (letra.equals(alfabeto[i])) {
                retorno = alfabeto[(i + deslocamento) % (alfabeto.length - 1)];
            }
        }
        return retorno;
    }

    public String decifraLetra(String letra) {
        // letra = letra.toLowerCase();// passa tudo para minusculo
        String retorno = null;
        for (int i = 0; i < alfabeto.length; i++) {
            if (letra.equals(alfabeto[i])) {
                retorno = alfabeto[((alfabeto.length - 1) + (i - deslocamento)) % (alfabeto.length - 1)];
            }
        }
        return retorno;
        // faz o deslocamento ao contrário
        // anda para a esquerda
        // retorna a letra que ocupa a posição correta do alfabeto
    }
}