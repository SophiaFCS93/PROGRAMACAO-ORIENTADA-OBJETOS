package Principal_ponto2D;

/* Crie subclasses para a classe Forma a fim de permitir calcular a área e o perímetro da respectiva forma */

public class Circulo extends Forma {
	
    public Circulo(Ponto2D[] pontos) { //a classe Circulo é filha da classe Forma
        super(pontos);
    }

    @Override
    public double calcularArea() {
    //A área de um círculo é pi vezes o raio elevado ao quadrado (A = π r²)
    return Math.PI * Math.pow(segmentos[0], 2);// 3,14 * raio²
    }

    @Override
    public double calcularPerimetro() {
        // O perímetro de um circulo é 
	return 2*Math.PI*segmentos[0]; // 2*3,14*raio
    }
} 

/* A constante Math.PI é usada para realizar vários cálculos matemáticos e científicos,
como encontrar a área e a circunferência de um círculo ou a área da superfície e o volume de uma esfera.
EXEMPLO: 
public static double areaOfCircle(int radius) {
    return Math.PI * Math.pow(radius, 2);

---------------------------------------------------------------------------------------

O perímetro de um circulo é calculado com a seguinte formula: C = 2 * π * r, onde:
C = comprimento da circunferência ou perímetro.
π = 3,14 (aproximadamente)
r = raio da circunferência (medida do centro à extremidade)
*/
