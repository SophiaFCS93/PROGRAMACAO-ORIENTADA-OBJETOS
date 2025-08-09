/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
public class Carta { // a classe Carta representa uma carta no baralho.
    private int valor;
    private String naipe;

    public Carta() {
        //inicializando o valor e o naipe da carta com valores nulos (zero e “ “);
        this.valor = 0;
        this.naipe = " ";
    }

    public Carta(int valor, String naipe) {
        //inicializando o valor e o naipe da carta com valores recebidos por parâmetro. 
        this.valor = valor;
        this.naipe = naipe;
    }

        
    /*método que compare o valor de duas cartas. Esse método deve retornar um 
    valor inteiro sendo: 1 para maior, 0 para igual; -1 para menor; */
    public int compararValor(Carta Carta2) {
        if (this.valor > Carta2.valor) {
            return 1;
        } else if (this.valor < Carta2.valor) {
            return -1;
        } else {
            return 0;
        }
    }
    
    //método que verifica se duas cartas são do mesmo naipe;
    public mesmoNaipe(Carta Carta2) {
        return this.naipe.equals(Carta2.naipe);
    }
}  
