/*
 Implemente uma classe chamada Ponto2D com funcionalidades de um ponto geométrico bidimensional. 
A classe deve possuir como atributos as coordenadas x e y, e três construtores: ---------------- ok
    • um sem parâmetros atribuindo coordenadas (0,0);
    • um contendo as coordenadas (x,y) como parâmetro;
    • e outro contendo um ponto bi-dimensional como parâmetro.

Defina métodos para atribuir (set) e obter as coordenadas do ponto (get) e um método para calcular a distância 
entre o ponto corrente e outro ponto passado como parâmetro.
 */
package Principal_ponto2D;

public class Ponto2D {
    private double x;
    private double y;
	
    public Ponto2D() { // construtor sem parâmetros atribuindo coordenadas (0,0);
    	this.x = 0.0;
    	this.y = 0.0;
    }
	
    public Ponto2D(double x, double y) { //construtor contendo as coordenadas (x,y) como parâmetro
        this.x = x;
	this.y = y;
    }
	
    public Ponto2D(Ponto2D ponto) { //construtor contendo um ponto bi-dimensional como parâmetro.
        this.x = ponto.getX();
	this.y = ponto.getY();
    }
	
    //METODOS GET E SET
    public double getX() {
	return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
        
    //------------------------METODO NECESSÁRIO A CLASSE -------------------
    //método para calcular a distância entre o ponto corrente e outro ponto passado como parâmetro.
    public double calcularDistancia(Ponto2D ponto) {
        return Math.sqrt(Math.pow(x - ponto.getX(), 2) + Math.pow(y - ponto.getY(), 2));
    }
}