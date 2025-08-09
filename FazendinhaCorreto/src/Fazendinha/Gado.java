/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Fazendinha;

/**
 *
 * @author User
 */
public class Gado { // sao 3 vacas
    private String nome; // acesso exclusivo da classe pq é privado
    private String corPelo;
    private double consumo; 
    
    public Gado (){
        nome = " ";
        corPelo = " ";
        consumo = 0.0;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){ // atribuição de valor ---- set
        this.nome = nome;
    } 
    
    public String getcorPelo(){
        return corPelo;
    }
    
    public void setcorPelo(String corPelo){
        this.corPelo = corPelo;
    } 
    
    public double getConsumo(){
        return consumo;
    }
    
    public void setConsumo (double consumo){
        this.consumo = consumo;
    }
    
    public double consumoMensal (){ // calculo o consumo mensal
        return this.consumo*30;
        
    }
}
