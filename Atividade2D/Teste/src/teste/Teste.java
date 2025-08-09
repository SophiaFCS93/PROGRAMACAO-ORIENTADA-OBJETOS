
package teste;

import Principal_ponto2D.Espaco2D;
import Principal_ponto2D.Forma;
import Principal_ponto2D.Ponto2D;
import java.util.Scanner;

/* Crie uma classe Teste que terá o método main() e instancie ao menos um tipo de cada forma destacada, 
informando ao usuário quais os tipos de triângulo foram formados. 
Calcule o total da área e o total do perímetro das formas criadas.  */

public class Teste {

    public static void main(String[] args) {
	Scanner leTeclado = new Scanner(System.in); //faz a leitura do numero que o usuario digitou
	Espaco2D espaco2D = new Espaco2D();
	Ponto2D[] pontos;
	Ponto2D ponto;
	int opcao;//decisao do usuário
		
	System.out.println("Esse é o menu do Espaço 2D");
	do {
            do {
		System.out.println("*******************");
                System.out.println("");
                System.out.println("Opções disponíveis: ");
                System.out.println("1 - Criar Forma");
		System.out.println("2 - Calcular área total");
		System.out.println("3 - Calcular perímetro total");
		System.out.println("4 - Mostrar polígonos criados");
		System.out.println("5 - Sair");
                System.out.println("->");
					
                opcao = leTeclado.nextInt();
                    if (opcao<1 || opcao>5) { // o usuario precida digitat uma opção entre 1 e 5. A opcao 5 é sair.
                        System.out.println("Opcao invalida! Tente novamente.");
                    }else {
                        switch (opcao) { // segue as instruções conforme a opção do usuário
                        case 1://criar forma
                            int opcao2;
                            do {
                                System.out.println("Digite o código do polígono desejado:");
                                System.out.println("1 - Circulo");
                                System.out.println("2 - Triangulo");
                                System.out.println("3 - Quadradado)");
                                System.out.println("->");
                                opcao2 = leTeclado.nextInt()+1;
                                if (opcao2<1 || opcao2>3) { //opcao2<1 pq um unico ponto não gera as figuras desejadas
                                    System.out.println("Opção invalida! Tente novamente.");
                                } else {
                                    do {
                                        pontos = new Ponto2D[opcao2];
                                        System.out.println("");
                                        for (int i=0; i<opcao2; i++) {
                                            System.out.printf("Digite os pontos:", i+1);
                                            System.out.print("X: ");
                                            double x = leTeclado.nextDouble();
                                            System.out.print("Y: ");
                                            double y = leTeclado.nextDouble();
                                            ponto = new Ponto2D(x,y);
                                            pontos[i] = new Ponto2D(ponto);
                                        }
                                        if (Forma.ehForma(pontos) == null) {
                                            System.out.println("Nenhuma figura foi gerada.Tente novamente.");
                                        } else {
                                            System.out.println("Figura criada com sucesso!!!!");
                                            espaco2D.adicionaForma(espaco2D.criaForma(pontos)); 
                                        }
                                    } while(Forma.ehForma(pontos) == null);
                                }
                            } while(opcao2<1 || opcao2>3);
                                break;
                        case 2:
                            System.out.printf( "Área total: ", espaco2D.calcularAreaTotal());
                            break;
                        case 3:
                            System.out.printf("Perímetro total: " ,espaco2D.calcularPerimetroTotal());
                            break;
                        case 4:
                            System.out.print(espaco2D.mostraFigura());
                            break;
                        }
                    }
                } while (opcao<1 || opcao>5);
        } while(opcao!=5);
            leTeclado.close();
    }
}
/* Quando usar o printf?
A função printf exibe um ou mais dados na tela. Para tanto ele deve receber pelo menos dois parâmetros, separados por vírgula: 
    um string de formato que define, através de caracteres especiais, os tipos dos dados a serem impressos e suas posições na linha de impressão;
    um dado a ser impresso.  */