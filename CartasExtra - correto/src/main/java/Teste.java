/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
public class Teste { 
    
/*Crie ao menos 2 instâncias de Carta para testar o funcionamento dos métodos da classe Carta
Exiba os resultados em tela.*/

    
    public static void main(String[] args) {
        Carta c1 = new Carta(10, "Copas");
        Carta c2 = new Carta(3, "Espadas");

        System.out.println("----- Carta 1 --- Valor = " + c1.compararValor(c2) + ", Mesmo Naipe = " + c1.mesmoNaipe(c2));
        System.out.println("----- Carta 2 --- Valor = " + c2.compararValor(c1) + ", Mesmo Naipe = " + c2.mesmoNaipe(c1));
    }
}
    
