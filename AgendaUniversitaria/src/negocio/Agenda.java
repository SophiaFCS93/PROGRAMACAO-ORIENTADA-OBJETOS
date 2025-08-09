
/*Os detalhes de contato serão indexados na agenda pelo nome, isto é, deverá ser possível fazer uma pesquisa na agenda pelo nome do contato. 
Sua agenda deverá ter as funções de incluir, alterar, pesquisar, listar contatos, persistir a agenda e ler a agenda do disco (caso exista).*/


package negocio;

import java.util.HashMap;
import servicos.ManipulaArquivoTexto;
//import servicos.Contato;

public class Agenda {
    HashMap<String,Contato> contatos;

    public Agenda(HashMap<String, Contato> contatos) {
        this.contatos = contatos;
    }

    public HashMap<String, Contato> getContatos() {
        return contatos;
    }

    public void setContatos(HashMap<String, Contato> contatos) {
        this.contatos = contatos;
    }
    
    
    public boolean incluirContato(Contato contato){
        if (existeContato(contato.getNome()) == false){ //o metodo existe contato é quem cai auxiliar incluirContato
            this.contatos.put(contato.getNome(), contato);
            return true;
        }
        return false;
    }
    
    public boolean existeContato (String nome) { //recebe diretamente a chave
        //se existe a chave, retorna true, se nao existe, retorna false
        return this.contatos.containsKey(nome);
        /* MÉTODO CONTAINSKEY() DA CLASSE HASHMAP 
        Este método irá procurar por uma chave dentro da tabela, ou seja, o valor da chave que você especificar neste método deve ser do mesmo
        tipo especificado em HashMap T<K,V>. O m[etodo pega o elemento-chave como parâmetro e retorna True se esse elemento estiver mapeado no mapa.

        Sintaxe: Hash_Map.containsKey(key_element)
        Parâmetros: o método usa apenas um parâmetro key_element que se refere à chave cujo mapeamento deve ser verificado dentro de um mapa.
        Valor de retorno: O método retorna verdadeiro booleano se a presença da chave for detectada, caso contrário, será falso. */
    } 
       
    public Contato consultarContato (String nome) throws ContatoInexistenteException{
    /*Caso seja feita uma consulta a um contato que não existe na agenda, deverá ser lançada uma
    exceção ContatoInexistenteException. Esse erro não deve provocar a finalização da execução. 
    Essa classe de exceção é uma extensão da classe Exception.*/
        if (existeContato(nome) == true){ //se o retorno do metodo existeContato for verdade, retorna o contato
            return contatos.get(nome);
        }
        //se o retorno do metodo existeContato for falso, lança a exceção
        throw new ContatoInexistenteException(); //throw é usado para lançar uma exceção        
    }

    public void removerContato (String nome){
        this.contatos.remove(nome);
    }
    
    public void persistirAgenda (){ //PERSISTIR É ESCREVER NO ARQUIVO, SALVAR NO BANCO DE DADOS, GRAVAR
        ManipulaArquivoTexto manipulaParaSalvar = new ManipulaArquivoTexto("agendaPessoal.txt"); //cria uma instancia para a classe que grava
        manipulaParaSalvar.gravarArquivo(contatos); //comando para salvar
    } 
    
    
    public void lerAgenda (){
        ManipulaArquivoTexto lerAgendaCriada = new ManipulaArquivoTexto ("agendaPessoal.txt");
        lerAgendaCriada.lerArquivo();
    } 
    
    
    public void exibirContato(String nome) {
    if (existeContato(nome)) {
        Contato contato = contatos.get(nome);
        System.out.println("Nome: " + contato.getNome());
        System.out.println("Telefone: " + contato.getTelefone());
        System.out.println("Email: " + contato.getEmail());
        // Adicione outras informações do contato que deseja exibir
    } else {
        System.out.println("Contato não encontrado na agenda.");
    }
}
    
}

/* METODO STARTSWITH DA CLASSE STRING  -- USAR NO METODO "CONSULTAR CONTATO"???
Este método da classe String verifica se a string dada começa com o prefixo da string especificada ou não.

Sintaxe: startsWith(String prefix)     
Parâmetro: este método usa um parâmetro que é do tipo string.
Tipo de retorno: este método retorna um valor booleano verdadeiro ou falso.

o startsWith verifica se a String começa com o valor especificado. Sendo que o método startsWith tem duas variações: 
uma com o parâmetro “int toffset” e outra sem, onde o método que contém o parâmetro “int toffset” serve para dizer de 
onde deve começar a verificação do inicio da String. 

EXEMPLO>>>>>>>>>>>>>>>> 
String valor = "DEVMEDIA - Java";
    System.out.println(valor.startsWith("DEV"));
    System.out.println(valor.startsWith("ME", 3));
Saída: 
true
true */