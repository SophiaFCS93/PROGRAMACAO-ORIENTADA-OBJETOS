
package visao;

import java.util.HashMap;
import java.util.Scanner;
import negocio.Agenda;
import negocio.Contato;
import negocio.ContatoInexistenteException;
import servicos.ManipulaArquivoTexto;

public class AppAgenda {

    public static void main(String[] args) {
        
         
            
            System.out.println("******** AGENDA DE CONTATOS ********");
            System.out.println("1. Incluir contato. ");
            System.out.println("2. Pesquisar contato. ");
            System.out.println("3. Consultar contato. ");
            System.out.println("4. Remover contato. ");
            System.out.println("5. Ler agenda do disco. ");
            System.out.println("6. Listar Contatos. ");
            System.out.println("0. Sair");
            System.out.println("**************************************");
            System.out.println(""); 
            System.out.print("Digite a opção desejada: ");
            int opcao_desejada;
            Scanner scannerTeclado = new Scanner(System.in);
            opcao_desejada = scannerTeclado.nextInt();

        // instanciando a classe Agenda
            HashMap<String, Contato> contatos = new HashMap<>();
            Agenda agenda = new Agenda(contatos);
            
        //Instanciando a classe ManipulaArquivoTexto
            ManipulaArquivoTexto manipulando = new ManipulaArquivoTexto("agendaPessoal.txt");

            switch (opcao_desejada){

            case 0: //0. Sair
                System.out.println("Volte sempre!");
                System.out.println("");
                break;


            case 1: //1. Incluir e gravar e persistir um contato ----> chamar o metodo incluir contato da classe Agenda
                //Há 3 etapas que fazem parte do armazenamento de dados em um arquivo: O arquivo é aberto - Os dados são gravados - O arquivo é fechado
                
                //1º INCLUIR CONTATOS
                Scanner scanner = new Scanner(System.in);
                System.out.print("Digite o nome do contato: ");
                String nome = scanner.nextLine();
                System.out.print("Digite o telefone do contato: ");
                String telefone = scanner.nextLine();
                System.out.print("Digite o endereço do contato: ");
                String endereco = scanner.nextLine();
                System.out.print("Digite o email do contato: ");
                String email = scanner.nextLine();
                Contato novoContato = new Contato(nome, telefone, endereco, email);// Criando uma instância da classe Contato com os dados informados pelo usuário
                agenda.incluirContato(novoContato);// Adicionando o novo contato à agenda


                //2º GRAVAR ARQUIVO : ABRE, GRAVA, FECHA, ABRE LEITURA, LE E FECHA
                //ManipulaArquivoTexto manipulando = new ManipulaArquivoTexto("agendaPessoal.txt");
                manipulando.abrirArquivoParaGravacao(); //abre o arquivo para gravação 
                manipulando.gravarArquivo(agenda.getContatos());//grava a agenda no arquivo
                manipulando.fecharArquivoGravacao();// Fecha o arquivo após a gravação
                
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura
                //ArrayList <Contato> contacto = manipulando.lerArquivo();// lê o arquivo
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura

                break;


            case 2: //2. Pesquisar contato. --> chamar o metodo existe contato
                //abre o arquivo para leitura , procura, fecha o arquivo, retorna se o contato existe ou nao
                
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura
                                
                System.out.print("Digite o nome do contato que deseja pesquisar: ");
                String nomeParaPesquisar = scannerTeclado.next();

                if (agenda.existeContato(nomeParaPesquisar)) {
                    System.out.println("O contato existe na agenda.");
                } else {
                    System.out.println("O contato não existe na agenda.");
                }
                
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura
                
                break;



            case 3://3. Consultar contato --> chamar o metodo consultarContato
                //abre o arquivo para leitura , procura, fecha o arquivo, retorna o contato
                
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura
                
                System.out.print("Digite o nome do contato que deseja consultar: ");
                String nomeParaConsultar = scannerTeclado.next();

                try {
                    Contato contatoConsultado = agenda.consultarContato(nomeParaConsultar);
                    System.out.println("Informações do contato:");
                    System.out.println("Nome: " + contatoConsultado.getNome());
                    System.out.println("Telefone: " + contatoConsultado.getTelefone());
                    System.out.println("Email: " + contatoConsultado.getEmail());
                } catch (ContatoInexistenteException e) {
                    System.out.println("Contato não encontrado na agenda.");
                }
                
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura
                
                break;



            case 4: //4. Remover contato. --> chamar o metodo removerContato
                //abre o arquivo para leitura , remove o contato, fecha o arquivo, retorna aviso de contato removido
                
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura
                
                System.out.println("Digite o nome do contato que deseja remover: ");
                String nomeParaRemover = scannerTeclado.next(); //lê o nome do contato a ser removido

                if (agenda.existeContato(nomeParaRemover)) {
                    agenda.removerContato(nomeParaRemover);
                    System.out.println("Contato removido com sucesso!");
                } else {
                    System.out.println("Contato não encontrado na agenda.");
                }
                
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura
                
                break;


            case 5:  // 6. Ler agenda do disco. -->> chamar o metodo lerAgenda
                        
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura
                
                agenda.lerAgenda();
                System.out.println("Agenda lida com sucesso.");
                
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura
                
                break;       



            case 6: // 6. Listar Contatos. --> exibir todos os contatos existentes
                //abre o arquivo para leitura , exibe os contatos, fecha o arquivo
               
                HashMap<String, Contato> listaDeContatos = agenda.getContatos();
                
                manipulando.abrirArquivoLeitura(); //abre o arquivo para leitura

                if (listaDeContatos.isEmpty()) {
                    System.out.println("A agenda está vazia.");
                } else {
                    System.out.println("Lista de Contatos:");
                    for (Contato contato : listaDeContatos.values()) {
                        agenda.exibirContato(contato.getNome());
                        System.out.println(); // Adicione uma linha em branco entre os contatos
                    }
                }
                
                manipulando.fecharArquivoLeitura(); //fecha o arquivo para leitura
                break;

            }    
    }
}


/*--------------- ESCREVENDO OS NOMES DA AGENDA ------------------------
        HashMap<String,Contato> contatos = new HashMap<>();
        //inserindo os contatos no hashmap
        contatos.put("Vayhad ", new Contato(" Vayhad "," 33330000 "," vayhad@gmail.com "," Rua A, 452"));
        contatos.put("Mona ", new Contato(" Mona "," 33330444 "," mona@gmail.com "," Rua B, 100"));
        contatos.put("Semora ", new Contato(" Semora "," 33361122 "," semora93@gmail.com "," Rua C, 08"));
        contatos.put("Yurreuza ", new Contato(" Yurreuza "," 33367788 "," yurreuza2000@gmail.com "," Rua D, 89"));
        contatos.put("Rowan ", new Contato(" Rowan "," 34220011 "," nicerowan@gmail.com "," Rua E, 246"));
        contatos.put("Isla ", new Contato(" Isla "," 34220011 "," isla_chica@gmail.com "," Rua F, 357"));
       
        
        ManipulaArquivoTexto manipulando = new ManipulaArquivoTexto("agendaPessoal.txt");
        manipulando.abrirArquivoParaGravacao();
        manipulando.gravarArquivo(contatos);
        
        manipulando.abrirArquivoLeitura();
        ArrayList <Contato> contacto = manipulando.lerArquivo();
        
        for(Contato aux : contacto){
            System.out.println(aux.getNome());
        }*/
