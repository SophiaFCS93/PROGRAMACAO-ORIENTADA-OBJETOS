
/* Classe adicional para realizar a entrada e saída de dados de sua agenda pessoal. 
Esta classe terá a responsabilidade de gravar/ler os dados em um arquivo texto no próprio diretório do seu projeto com o nome “agendaPessoal.txt” */


package servicos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
import negocio.Contato;

public class ManipulaArquivoTexto {
    private String arquivo;
    private Formatter gravador;
    private Scanner leitor;

    public ManipulaArquivoTexto(String nome){
        this.arquivo = nome;
        
    }

    public String getArquivo() {
        return arquivo;
    }

    public void setArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public Formatter getGravador() {
        return gravador;
    }

    public void setGravador(Formatter gravador) {
        this.gravador = gravador;
    }

    public Scanner getLeitor() {
        return leitor;
    }

    public void setLeitor(Scanner leitor) {
        this.leitor = leitor;
    }
    
    //METODOS ESTABELECIDOS 
    
    public void abrirArquivoParaGravacao(){
        try {
            gravador = new Formatter(arquivo);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            //PRINTA o erro na tela
            
        }
    }
    
    public void gravarArquivo(HashMap<String,Contato> contatos){
        
        Set<String> chaves = contatos.keySet();
        
        for(String chave : chaves){ //percorre as chaves do hashmap
            Contato contato = contatos.get(chave);
            gravador.format("%s;%s;%s;%s\n", 
                    contato.getNome(),
                    contato.getTelefone(),
                    contato.getEmail(),
                    contato.getEndereco());
        }
        fecharArquivoGravacao();
    }
    
    public void fecharArquivoGravacao(){
        gravador.close();
    }
    
    public void abrirArquivoLeitura(){
        try {
            leitor = new Scanner(new File(arquivo));
        } catch (FileNotFoundException ex) {
            System.err.print("O arquivo " + arquivo + " não pôde ser aberto!");
        }
    }
    
    public ArrayList<Contato> lerArquivo(){
        ArrayList<Contato> retorno = new ArrayList<>();
        
        while(leitor.hasNext()){
            String[] txt = leitor.nextLine().split(";");
            Contato aux = new Contato(txt[0],txt[1],txt[2],txt[3]);
            retorno.add(aux);
        }
        fecharArquivoLeitura();
        return retorno;
    }
    
    public void fecharArquivoLeitura(){
        if(leitor != null){
            leitor.close();
        }
    }
}

/*Para tratar as exceções em Java são utilizados os comandos try e catch. Sintaxe:

try {
  //trecho de código que pode vir a lançar uma exceção
}
catch(tipo_exceçao_1 e){
  //ação a ser tomada
}
catch(tipo_exceçao_2 e){
  //ação a ser tomada
}
catch(tipo_exceçao_n e){
  //ação a ser tomada
}*/
