
package suportetecnico;

import SuporteTec.Interpretadora;
import SuporteTec.SuporteTecnico;
import java.util.HashSet;
import java.util.Scanner;

public class CallCenter {
    
    public static void main(String[] args) {
    String problema; //declaração da string problema
    String opcao;//declaração da string opcao
    
    SuporteTecnico suporteAoCliente = new SuporteTecnico();
    // criando um objeto da classe SuporteTecnico que guarda as respostas do banco de soluções
    Interpretadora interpretadora = new Interpretadora();
    // criando um objeto da classe Interpretadora que possui o metodo interpretar
            
    Scanner scannerTeclado = new Scanner(System.in);
    System.out.println("Bem-vindo ao sistema de Suporte Técnico!");
    
    do{
        System.out.println("Pressione <enter> para continuar ou digite 'sair' para sair do sistema:");
        System.out.println(" ");
        opcao = scannerTeclado.nextLine();//chamada de metodo para retornar uma string: nextLine
        if(opcao.equals("sair")){
            break;
        }else{
            System.out.println("Descreva seu problema de maneira sucinta.");
            problema = scannerTeclado.nextLine();

            interpretadora.interpretar(problema);
            HashSet<String> palavrasChavesUsuario = interpretadora.getPalavraChave();

            String retorno = suporteAoCliente.buscaSolucaoEspecifica(palavrasChavesUsuario);

            if (retorno !=null)
                System.out.println(retorno);
            else
                System.out.println(suporteAoCliente.buscaSolucaoPadrao());
        }    
    }while (true);
  }
}