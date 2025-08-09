
package servicos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Scanner;

/*ManArqTexto – classe que implementa os métodos de acesso a arquivo texto;*/  

public class ManipulaArquivoTexto {
    
    //metodo que abre, lê e fecha o arquivo criado
    public static ArrayList<String> abreLerFecha(String nomeArquivo){
       ArrayList<String> retorno = new ArrayList<>();
        try {
            Scanner input = new Scanner(new File(nomeArquivo));
            while(input.hasNext()){
                String linha = input.nextLine();
                retorno.add(linha);
            }
            input.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
       return retorno;
    }
    
    
    //metodo que abre, abre o arquivivo, grava as informações no arquivo e fecha o arquivo criado
    public static void abreGravaFecha(String nomeArquivo, ArrayList<String> dados){
        try {
            Formatter gravador = new Formatter(nomeArquivo);
            for(String linha : dados){
                gravador.format("%s\n", linha);
            }
            gravador.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
        
    }
    
} 

//Implemente um programa em Java que será capaz de cifrar e decifrar uma frase lida do arquivo texto
//“mensagemDecifrada.txt” e “mensagemCifrada.txt”, respectivamente, ou lida do teclado. */
