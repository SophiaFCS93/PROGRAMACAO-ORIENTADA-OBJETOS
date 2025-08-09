package visao;

// código resultado da ajuda/discussão com Joao Santos da mesma turma 

import java.util.*;
import dominio.Chave;
import dominio.CifraDeCesar;
import dominio.DecifragemInvalidaException;
import servicos.ManipulaArquivoTexto;

/* Enigma – aplicativo Java (classe que contém o método main);  */

public class Enigma {

    public static void main(String[] args) {

        Scanner leTeclado = new Scanner(System.in); //le a entrada do teclado
        ManipulaArquivoTexto manArqTexto = new ManipulaArquivoTexto();// instancia novo objeto
        Chave chave = new Chave(3); //instancia novo objeto e define o deslocamento
        CifraDeCesar cifraDeCesar = new CifraDeCesar(chave);//instancia novo objeto

        ArrayList<String> mensagensDecifradas = ManipulaArquivoTexto.abreLerFecha("mensagemDecifrada.txt"); //cria o arquivo texto
        ArrayList<String> mensagensCifradas = new ArrayList<>();

        for(String mensagemDecifrada: mensagensDecifradas){
            String mensagemCifrada = cifraDeCesar.cifrar(mensagemDecifrada);
            mensagensCifradas.add(mensagemCifrada);
        }

        ManipulaArquivoTexto.abreGravaFecha("mensagemCifrada.txt", mensagensCifradas);//cria o arquivo texto

        int option = 0; // entrada do usuario
        
        int limiteMaximo = mensagensDecifradas.size() - 1;
        int limiteMinimo = 0;


        boolean whileLoop = true;
        System.out.println("***** CIFRA & DECIFRA *****");

        while(whileLoop) {
            Random random = new Random(); //Escolhendo a frase aleatoria
            int fraseAleatoria = random.nextInt(limiteMaximo - limiteMinimo + 1) + limiteMinimo;
            //menu de opções a ser exibido no console
            System.out.println("1 - Tentar decifrar mensagens");
            System.out.println("2 - Inserir novas mensagens cifrada");
            System.out.println("3 - Inserir novas mensagens decifrada");
            System.out.println("0 - Encerrar o programa");
            System.out.println("Digite a opção desejada: ");
            option = leTeclado.nextInt();
            //descrição dos comandos conforme a opçao desejada
            switch (option) {
                case 0:
                    //sair do programa
                    whileLoop = false;
                    break;
                case 1:
                    //Tentar decifrar mensagens
                    System.out.println("A chave de cifra utilizada foi: " + chave.getDeslocamento());
                    System.out.println("Tente decifrar a frase: " + mensagensCifradas.get(fraseAleatoria));
                    while (true) {
                        try{
                            Scanner leTeclado2 = new Scanner(System.in);
                            String tentaticaUsuario = leTeclado2.nextLine();
                            cifraDeCesar.validarFrases(mensagensCifradas.get(fraseAleatoria), tentaticaUsuario);
                            System.out.println("Parabéns! Voce acertou.");
                            break;

                        } catch (DecifragemInvalidaException e) {
                            System.out.println("Mensagem inválida. Tente novamente.");
                            System.out.println("Gostaria de tentar novamente?");
                            System.out.println("1 - Sim");
                            System.out.println("2 - Não");
                            int tentarNovamente = leTeclado.nextInt();
                            if (tentarNovamente == 2) {
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    // Inserir novas mensagens cifrada
                    System.out.println("Digite a mensagem cifrada");
                    Scanner leTeclado2 = new Scanner(System.in);
                    String fraseCifrada = leTeclado2.nextLine();
                    try {
                        mensagensCifradas.add(fraseCifrada);

                        mensagensDecifradas.add(cifraDeCesar.decifrar(fraseCifrada));

                        ManipulaArquivoTexto.abreGravaFecha("mensagemCifrada.txt", mensagensCifradas);
                        ManipulaArquivoTexto.abreGravaFecha("mensagemDecifrada.txt", mensagensDecifradas);
                    } catch (DecifragemInvalidaException e) {
                        System.out.println("Não foi possivel adicionar essa frase. Tente novamente.");
                    }
                    break;
                case 3:
                    // Inserir novas mensagens decifrada
                    System.out.println("Digite a mensagem decifrada");
                    Scanner leTeclado3 = new Scanner(System.in);
                    String fraseDecifrada = leTeclado3.nextLine();
                    mensagensDecifradas.add(fraseDecifrada);
                    mensagensCifradas.add(cifraDeCesar.cifrar(fraseDecifrada));

                    ManipulaArquivoTexto.abreGravaFecha("mensagemCifrada.txt", mensagensCifradas);
                    ManipulaArquivoTexto.abreGravaFecha("mensagemDecifrada.txt", mensagensDecifradas);
                    break;
            }
        }
    }
}