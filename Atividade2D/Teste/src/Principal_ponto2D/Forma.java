
/* Implemente uma classe abstrata Forma usando como base a classe Ponto2D

A classe Forma deve possuir um conjunto de pontos, que podem ser:
    • os vértices de um triângulo;
    • os vértices de um quadrado; 
    • os pontos que formam um raio de um círculo.

Crie um método estático na classe Forma que recebe um conjunto de pontos como parâmetros e
permita que seja possível verificar se esses pontos formam um triângulo, um quadrado ou um círculo. Retorne o respectivo objeto.
Obs: Para verificar se os pontos formam um triângulo, você deve verificar se a soma de dois lados é maior que o terceiro lado.*/

package Principal_ponto2D;

public abstract class Forma {
    private Ponto2D[] pontos; //conjunto de pontos
    protected double[] segmentos;//lados de cada figura
	
    //METODOS CONSTRUTORES
    public Forma() {
    }
	
    public Forma(Ponto2D[] pontos) {
        this.pontos = pontos;
		
        if (pontos.length == 2)
            segmentos = new double[1];
        else
            segmentos = new double[pontos.length];
		
	if (pontos.length == 2) {
            segmentos[0] = pontos[0].calcularDistancia(pontos[1]);
	} else {
            for (int i=0; i<pontos.length; i++) {
                if (i == pontos.length-1) {
                    segmentos[i] = pontos[i].calcularDistancia(pontos[0]);
		} else {
                    segmentos[i] = pontos[i].calcularDistancia(pontos[i+1]);
		}
            }
	}
    }
	
    //METODOS GET E SET
    public Ponto2D[] getPontos() {
        return pontos;
    }

    public void setPontos(Ponto2D[] pontos) {
        this.pontos = pontos;
    }

    public double[] getSegmentos() {
        return segmentos;
    }

    public void setSegmentos(double[] segmentos) {
    	this.segmentos = segmentos;
    }
        
        
    //método estático na classe Forma que recebe um conjunto de pontos como parâmetros 
    //permite que seja possível verificar se esses pontos formam um triângulo, um quadrado ou um círculo. Retorne o respectivo objeto.
    public static Forma ehForma(Ponto2D[] pontos) {
        Forma retorno = null;
		
	switch (pontos.length) {
	case 2: //se o usuario informar 2 pontos, teremos um circulo
            if (ehCirculo(pontos)) {
                retorno = new Circulo(pontos);
            }
            break;
	case 3: // três pontos indicam um triangulo 
            if (ehTriangulo(pontos)) {
                retorno = new Triangulo(pontos);
            }
            break;
	case 4: // com 4 pontos se forma um quadrado
            if (ehQuadrado(pontos)) {
		retorno = new Quadrado(pontos);
            }
            break;
            }
	return retorno;
    }
	
    //se os pontos formam um triângulo, você deve verificar se a soma de dois lados é maior que o terceiro lado
    private static boolean ehTriangulo(Ponto2D[] pontos) {
        Triangulo aux = new Triangulo(pontos);
	
        if ((aux.segmentos[0] < aux.segmentos[1]+aux.segmentos[2]) || (aux.segmentos[1] < aux.segmentos[0]+aux.segmentos[2]) || (aux.segmentos[2] < aux.segmentos[0]+aux.segmentos[1])) {
            return true;
        }
        return false;
    }
	
    private static boolean ehQuadrado(Ponto2D[] pontos) {
        Quadrado aux = new Quadrado(pontos);
        if (aux.segmentos[0]==aux.segmentos[1] && aux.segmentos[1]==aux.segmentos[2] && aux.segmentos[2]==aux.segmentos[3]) {
            return true;
        }
        return false;
    }
	
    private static boolean ehCirculo(Ponto2D[] pontos) {
        Circulo aux = new Circulo(pontos);
        if (aux.segmentos[0] > 0) {
            return true;
        }
        return false;
    }
	
    public abstract double calcularArea(); // METODO CALCULAR AREA DA CLASSE MAE
	
    public abstract double calcularPerimetro();// METODO CALCULAR PERIMETRO DA CLASSE MAE
}
    
/*Uma classe abstrata é desenvolvida p/ representar entidades e conceitos abstratos,sendo utilizada como uma classe pai, pois não pode ser instanciada. */

/* Uma classe abstrata normalmente possui métodos abstratos. 
Esses métodos são implementados nas suas classes derivadas concretas com o objetivo de definir o comportamento específico. 
O método abstrato define apenas a assinatura do método e, portanto, não contém código assim como feito nas Interfaces. */ 

/* Uma classe abstrata pode também possuir atributos e métodos implementados, componentes estes que estarão integralmente acessíveis nas subclasses, 
a menos que o mesmo seja do tipo private. Como todo método abstrato precisa ser implementado pela classe filha, então não pode ser private, 
pois não seria visível na subclasse. */