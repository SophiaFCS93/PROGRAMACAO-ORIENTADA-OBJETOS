/*
Implemente um programa em Java que será capaz de cifrar e decifrar uma frase lida do arquivo texto “mensagemDecifrada.txt” e “mensagemCifrada.txt”,
respectivamente, ou lida do teclado. Para isso, utilize o algoritmo da Cifra de César cuja lógica está explicada abaixo: A ação da Cifra de César
é trocar cada letra do alfabeto por outra deslocada um número de vezes fixo. No exemplo da imagem acima, há um deslocamento de 3, então o B do texto 
normal se torna E no texto cifrado.

O programa deverá cifrar uma mensagem lida do arquivo texto e permitir ao usuário tentar decifrá-la, exibindo para isso, a chave de deslocamento 
utilizada na cifragem. Caso o usuário não acerte a mensagem, deverá ser lançada uma exceção “DecifragemInvalidaException”, que será tratada a fim 
de permitir nova tentativa ao usuário, até que ele decida interromper as tentativas ou acerte a mensagem. 

As mensagens cifradas e decifradas , ou seja, o log da execução, deverá ser armazenado nos respectivos arquivos texto  */
package visao;

import dominio.Chave;
import dominio.CifraDeCesar;
import dominio.DecifragemInvalidaException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import servicos.ManipulaArquivoTexto;

/* Enigma – aplicativo Java (classe que contém o método main);  */

public class Enigma {
    
    public static void main(String[] args) { 
    
         // -------- ESSA SERIA A ORDEM?????
        //O programa deverá cifrar uma mensagem lida do arquivo texto mensagemDecifrada e permitir ao usuário tentar decifrá-la
        // o que deve ser feito: abre o arquivo mensagemDecifrada, lê o arquivo e as frases que estão nele
        // cifra o que está escrito nesse arquivo
        //fecha o arquivo mensagemDecifrada
        //abre o arquivo mensagemCifrada
        //grava no arquivo mensagemCifrada.txt
        //imprime na tela para o usuário 
        //aguarda para ver se o usuário irá decifrar//
    
        Scanner leTeclado = new Scanner(System.in); //le a entrada do usuario
        ManipulaArquivoTexto manArqTexto = new ManipulaArquivoTexto(); // cria um novo objeto da classe manipulaArquivoTexto
        Chave chave = new Chave(3); //definimos o tamanho do deslocamento a ser feito para cifrar uma mensagem
        CifraDeCesar cifraDeCesar = new CifraDeCesar(chave); //criamos um novo objeto da classe cifraDeCesar que recebe o deslocamento

        ArrayList<String> mensagemDecifrada = ManipulaArquivoTexto.abreLerFecha("mensagemDecifrada.txt"); //cria mensagemDecifrada.txt
        String mensagemCifrada = cifraDeCesar.cifrar(mensagemDecifrada.get(0)); // cifra a mensagem do mensagemDecifrada.txt
        ManipulaArquivoTexto.abreGravaFecha("mensagemCifrada.txt", (ArrayList<String>) Arrays.asList(mensagemCifrada)); //abre mensagemCifrada.txt

        System.out.println("***** CIFRA & DECIFRA *****");
        

        while (true) {
            try {
                System.out.println("Digite a mensagem a ser decifrada:");
                String mensagemCifradaUsuario = leTeclado.nextLine();
                String mensagemDecifradaUsuario = cifraDeCesar.decifrar(mensagemCifradaUsuario);
                System.out.println("Mensagem decifrada: " + mensagemDecifradaUsuario);
                
                ArrayList<String> novaMensagem = new ArrayList<>();
                novaMensagem.add("Mensagem cifrada: " + mensagemCifradaUsuario);
                novaMensagem.add("Mensagem decifrada: " + mensagemDecifradaUsuario);
                ManipulaArquivoTexto.abreGravaFecha("novaMensagem.txt", novaMensagem);
                break;
            } catch (DecifragemInvalidaException e) {
                System.out.println("Mensagem inválida. Tente novamente.");
                ArrayList<String> novaMensagem = new ArrayList<>();
                String mensagemCifradaUsuario = leTeclado.nextLine();
                novaMensagem.add("Tentativa de decifragem inválida: " + mensagemCifradaUsuario);
                ManipulaArquivoTexto.abreGravaFecha("novaMensagem.txt", novaMensagem);
                chave.setDeslocamento(chave.getDeslocamento() + 1);
            }
        }
    }
}   

