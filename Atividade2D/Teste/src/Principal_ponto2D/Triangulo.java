
/* Crie subclasses para a classe Forma a fim de permitir calcular a área e o perímetro da respectiva forma
Os triângulos, uma vez formados, podem ser dos tipos equilátero, isósceles ou escaleno, 

A área do triângulo pode ser calculada por:
    ◦ sp = (lado1 + lado2 + lado3) / 2, onde sp é o semi-perímetro
    ◦ área = √(sp * (sp – lado1) * (sp – lado2) * (sp – lado3)) */

package Principal_ponto2D;

public class Triangulo extends Forma { //a classe Triangulo é filha da classe Forma
    public Triangulo(Ponto2D[] pontos) {
        super(pontos);
    }

    /*A anotação @Override indica que o método da classe filha substitui o método da classe base. 
    VANTAGENS: 
    1)Se o método anotado não substituir nada, o compilador emitirá um aviso.
    2) Isso pode ajudar a tornar o código-fonte mais legível.*/
	
    @Override
    public double calcularArea() { //calcula a area de um triangulo
    //área é calculada pelo produto entre o comprimento da base e da altura dividido por dois. 
        double sp = calcularPerimetro()/2;
		
        return Math.sqrt(sp * (sp-segmentos[0]) * (sp-segmentos[1]) * (sp-segmentos[2])); // math.sqrt 
    //A função Math.sqrt() retorna a raiz quadrada de um número
    //nesse caso retorna a raiz quadrada das opetações entre ()
    }

    @Override
    public double calcularPerimetro() {
    //Para calcular o perímetro de um triângulo, basta somar os seus segmentos
    // Cada segmento pode ter um tamanho e isso caracteriza o tipo do triangulo, responsabilidade do método abaixo
        double perimetro=0;
        for (int i=0; i<segmentos.length; i++) {
            perimetro += segmentos[i];
        }
        return perimetro;
    }
    
    public String tipoTriangulo() { //analisando os lados de um triangulo
    String tipo;
		
    if (segmentos[0]!=segmentos[1] && segmentos[1]!=segmentos[2]) {
        tipo = "Escaleno";
    } else if (segmentos[0]==segmentos[1] && segmentos[1]==segmentos[2]) {
        tipo = "Equilatero";
    } else {
        tipo = "Isosceles";
    }
    return tipo;
       
    //Um triângulo equilátero possui os três lados iguais.
    //Um triângulo isósceles possui dois lados iguais.
    // Um triângulo escaleno não possui nenhum lado igual a outro.
    }
}