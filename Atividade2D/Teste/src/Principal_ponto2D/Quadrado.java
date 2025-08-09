
package Principal_ponto2D;

/*  Crie subclasses para a classe Forma a fim de permitir calcular a área e o perímetro da respectiva forma  */
    
public class Quadrado extends Forma { //a classe Quadrado é filha da classe Forma
	
    public Quadrado(Ponto2D[] pontos) {
        super(pontos);
    }

    @Override
    public double calcularArea() {
        return Math.pow(segmentos[0], 2);
        //math.pow é usado para calcular a potência dos números, tanto inteiros quanto duplos.
        //SINTAXE: Math.pow( base,  exponent) ____ EX: public static double pow(double base, double exponent)
        //segmentos[0] é a base 
        // 2 é o expoente
    }

    @Override
    public double calcularPerimetro() {
    ////Para calcular o perímetro de um quadrado, basta somar todos os seus segmentos ou multiplicar um lado por 4.
        return 4*segmentos[0];
    }
}

//------------------ COMO USAR MATWH.POW ------------------------------- 
/*import java.lang.Math;
public class MyClass{
    public static void main(String []args){
       double answer = Math.pow(5, 4);
// java.lang.Math.pow() method

       System.out.println("5 raised to the power of 4 = " + answer);
    }
}*/