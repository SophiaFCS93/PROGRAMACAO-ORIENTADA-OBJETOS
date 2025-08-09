

package servicos;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

//essa classe lê o arquivo contido na pasta em que se encontram as palavras que fazem parte do jogo da forca

public class TextFileApp {
    
    public TextFileApp() {
    //metodo construtor
    }

    public static ArrayList<String> lerArquivo(String nomeArquivo){ //metodo que le o arquivo
        //le um arquivo de texto e retorna seu conteúdo como uma lista de strings denominada retorno.
        ArrayList<String> retorno = new ArrayList<>();
		
	try{
            //criando um objeto Scanner para ler o conteúdo de um arquivo especificado pelo caminho (nomeArquivo)
            //"Paths.get(nomeArquivo": cria um objeto do tipo Path, que representa um caminho p/ o arquivo desejado
            Scanner leitor = new Scanner(Paths.get(nomeArquivo));
            while(leitor.hasNext()) {
		retorno.add(leitor.next());
            }
		leitor.close();
            }catch(IOException e) {	
		e.printStackTrace();
            }
            return retorno;
	}
}