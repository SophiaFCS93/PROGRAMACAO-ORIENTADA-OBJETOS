
/*  DICA DE CLASSE DADA PELA PROFESSORA EM DIA DE AULA 
public class Espaco2D {
	private ArrayList<Forma> formas;
	
	public Espaco2D() {
		formas = new ArrayList<>();
	}
	
	public Forma criaForma(Ponto2D[] pontos) {
		return Forma.geraForma(pontos);
	}
	
	public void adicionaForma(Forma forma) {
		formas.add(forma);
	}

} */ 

package Principal_ponto2D;

import java.util.ArrayList;

public class Espaco2D {
    private ArrayList<Forma> formas;
	
    //METODO CONSTRUTOR
    public Espaco2D() {
	formas = new ArrayList<>();
    }
    
    //METODOS GET E SET
    public ArrayList<Forma> getFormas() {
        return formas;
    }	
	
    public void setFormas(ArrayList<Forma> formas) {
	this.formas = formas;
    }
    
    //METODOS NECESSÁRIOS
    public Forma criaForma(Ponto2D[] pontos) {
	Forma forma = Forma.ehForma(pontos);
	return forma;
    }
	
    public Forma adicionaForma(Forma forma) {
        formas.add(forma);
        return null;
    }
	
    
    public String mostraFigura() { // informa ao usuário se a figura formada é circulo, triangulo ou quadrado
	String feedback = "Figura:: ";
	System.out.println();
	
        for (int i=0; i<formas.size(); i++) {
            if (i>0) {
		feedback += "Forma geométrica: ";
            }
	    if (formas.get(i) instanceof Circulo) {
		feedback += "Circulo";
            } else if (formas.get(i) instanceof Triangulo) {
                feedback += String.format("Triangulo %s", exibeTriangulo(formas.get(i)));
            } else if (formas.get(i) instanceof Quadrado) {
		feedback += "Quadrado";
            } else {
		feedback = null;
            }
            feedback += String.format("%nArea: %.1f%nPerimetro: %.1f%n%n", formas.get(i).calcularArea(), formas.get(i).calcularPerimetro());
        }
		
        return feedback;
    }
	
    public String exibeTriangulo(Forma forma) {
	return ((Triangulo)forma).tipoTriangulo();
    }
	
    public double calcularAreaTotal() { //soma de todas as areas
        double areaTotal = 0;
	for(int i=0; i<formas.size(); i++) {
            areaTotal += formas.get(i).calcularArea();
	}
	return areaTotal;
    }
	
    public double calcularPerimetroTotal() { // soma de todos os perimetros
        double perimetroTotal=0;
	for (int i=0; i<formas.size(); i++) {
            perimetroTotal += formas.get(i).calcularPerimetro();
	}
	return perimetroTotal;
    }
}