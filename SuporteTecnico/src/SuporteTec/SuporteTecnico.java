
package SuporteTec;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/*A classe denominada SuporteTecnico,terá os seguintes campos:
     bancoSolucao, do tipo HashMap<String,String>; ------------------------ok
     respostaPadrao, do tipo ArrayList<String>; ---------------------------ok

Esta classe deverá conter os seguintes métodos:
     um construtor que cria campos definidos;------------------------------------------------------
     um método que inicializa os campos definidos (a ser invocado pelo construtor);----------------
     um método para buscar uma solução, conforme o problema apresentado – a ser passado como parâmetro;-----------------------------
     um método para buscar uma “solução padrão” aleatória, caso não exista solução prevista para o problema apresentado;-------------*/

public class SuporteTecnico {
    private HashMap <String,String> bancoSolucao;  
    private ArrayList <String> respostaPadrao;
        
    public SuporteTecnico(){ 
        this.bancoSolucao = new HashMap<>();//sintaxe da declaração e instanciamento: Map<String,String> dddPorMunicipio = new HashMap<>()
        this.respostaPadrao = new ArrayList<>();//sintaxe da declaração e instanciamento: List<Pessoa> pessoas = new ArrayList<>()
        inicializa();
    }
    
    //metodos get e set
    public HashMap<String, String> getBancoSolucao() {
        return bancoSolucao;
    }

    public void setBancoSolucao(HashMap<String, String> bancoSolucao) {
        this.bancoSolucao = bancoSolucao;
    }

    public ArrayList<String> getRespostaPadrao() {
        return respostaPadrao;
    }

    public void setRespostaPadrao(ArrayList<String> respostaPadrao) {
        this.respostaPadrao = respostaPadrao;
    }
    
    // um método que inicializa os campos definidos (a ser invocado pelo construtor);
    private void inicializa(){
    
        //-----------preenchendo o HashMap com o banco de soluções dado ------------------------------
        //put(chave, valor): adiciona uma chave indexando um valor no dicionário
        //o método para adicionar em um HashMap é .put().
        //EXEMPLO: Map<String,String> dddPorMunicipio = new HashMap<>(); >> dddPorMunicipio.put("São Paulo", "11");
        bancoSolucao.put("lento", "Penso que o problema está relacionado com o hardware. Fazer um upgrade\n do seu processador deve resolver o problema de performance. Você tem algum\n problema com o software?");
        bancoSolucao.put("performance", "A performance está próxima do esperado nos testes que realizamos. Você está\n executando algum outro processo em paralelo?");
        bancoSolucao.put("bug", "Bom, você sabe, todo software pode ter algum problema. Mas nossos engenheiros de software\n já estão atuando no problema para solucioná-lo. Você poderia descrever seu problema\n com mais detalhes?");
        bancoSolucao.put("buggy", "Bom, você sabe, todo software pode ter algum problema. Mas nossos engenheiros de software\n já estão atuando no problema para solucioná-lo. Você poderia descrever seu problema\n com mais detalhes?");
        bancoSolucao.put("windows", "Este é um problema do sistema operacional Windows. Por favor, \n entre em contato com a Microsoft. Não há nada que possamos fazer neste caso.");
        bancoSolucao.put("macintosh", "Este é um problema do sistema operacional Mac. Por favor, \n entre em contato com a Apple. Não há nada que possamos fazer neste caso.");
        bancoSolucao.put("caro", "O preço do nosso produto é competitivo. Você já fez uma pesquisa de mercado\n e comparou todas as características do nosso software com outras ofertas de mercado?");
        bancoSolucao.put("instalacao","A instalação é simples e direta. Nós temos programas de instalação previamente configurados\n que farão todo o trabalho para você. Você já leu as instruções\n de instalação?");
        bancoSolucao.put("memoria", "Se você observar detalhadamente os requisitos mínimos de sistema, você verá que\n a memória requerida é 1.5 giga byte. Você deverá adquirir\n mais memória. Mais alguma coisa que deseja saber?");
        bancoSolucao.put("linux", "Nós consideramos seriamente o suporte Linux. Mas existem muitos problemas.\n Muitos deles dizem respeito a versões incompatíveis. Você poderia ser\n mais preciso?");
        bancoSolucao.put("danificaram", "Bom, nosso software não danificaria seu sistema. Deve ser algo específico\n no seu sistema. Diga-me sobre sua configuração.");
        bancoSolucao.put("danificou",  "Bom, nosso software não danificaria seu sistema. Deve ser algo específico\n no seu sistema. Diga-me sobre sua configuração.");

        //-----------preenchendo o array com o banco de respostas-padrao dado ----------------------
        //add(elemento): adiciona elemento no final da lista
        //nome do array.add(elemento)
        //EXEMPLO: List<Pessoa> pessoas = new ArrayList<>(); >>>>> pessoas.add(new Pessoa("João", 34));
        respostaPadrao.add("Isso soa estranho. Você poderia descrever o problema com mais detalhes?");
        respostaPadrao.add("Nenhum outro cliente detalhou um problema parecido com este. \n Qual é a sua configuração de sistema?");
        respostaPadrao.add("Isso parece interessante. Diga-me mais a respeito...");
        respostaPadrao.add("Preciso de maiores informações a respeito.");
        respostaPadrao.add("Você já verificou se existe algum conflito de DLL?");
        respostaPadrao.add("Isso está descrito no manual. Você já deu uma lida no manual que veio junto do seu software?");
        respostaPadrao.add("Sua descrição não foi satisfatória. Você já procurou um técnico\n que poderia detalhar melhor este problema?");
        respostaPadrao.add("Isso não é um problema, é apenas uma característica do software!");
        respostaPadrao.add("Você poderia explicar melhor?");
    }
        
// um método para buscar uma solução, conforme o problema apresentado – a ser passado como parâmetro;
    public String buscaSolucaoEspecifica(HashSet<String> problemas){
        for (String palavraChaveUsuario: problemas){
            String resposta = bancoSolucao.get(palavraChaveUsuario);//resposta = valor de alguma key que está declarado no bancoSolucao
            if (resposta!= null)
                return resposta;
        }
        return null; //nao encontrou nenhuma resposta dentro do banco de soluções especificas
    }
                 
// um método para buscar uma “solução padrão” aleatória, caso não exista solução prevista para o problema apresentado; - sem parametro
    public String buscaSolucaoPadrao(){//ARRAY. SORTEIO DE SOLUÇÕES , ESCOLHA ALEATORIA 
    //usar SecureRandom
        SecureRandom random = new SecureRandom();
        int aux;
        aux = random.nextInt(respostaPadrao.size());
        //para nao sortear uma posição do array que nao existe, usamos o SIZE para especificar o tam do array
        return (respostaPadrao.get(aux));
    }
}