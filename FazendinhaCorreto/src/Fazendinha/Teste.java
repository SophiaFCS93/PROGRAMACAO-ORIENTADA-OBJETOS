/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Fazendinha;

/**
 *
 * @author User
 */
public class Teste { // classe eh o codigo, eh o qu cria o objeto. 
    //objeto é a representaçao da classe em memoria
    
    public static void main(String[] args) { // digitar psvm + tab
        
        System.out.println("Esta é a fazenda do Sr.Mc Donald!"); // digitar sout + tab
        System.out.println(" ");
        
        // ----------------------CAVALO---------------------------------
        Cavalo c1 = new Cavalo (); //construindo um objeto
        Cavalo c2 = new Cavalo ();
        
        c1.setNome ("Veloz");
        c1.setcorPelo ("Malhado");
        c1.setConsumo (6.0);//kg por dia
                
        c2.setNome ("Duquesa");
        c2.setcorPelo("Cinza");
        c2.setConsumo (3.0);//kg por dia
        
         // ------------------------GADO-------------------------------------
        Gado cow1 = new Gado ();
        Gado cow2 = new Gado ();
        Gado cow3 = new Gado ();  
        
        cow1.setNome ("Mimosa");
        cow1.setcorPelo ("Vermelho");
        cow1.setConsumo (10.0);//kg por dia
        
        cow2.setNome("Lulu");
        cow2.setcorPelo ("Branco");
        cow2.setConsumo (12.0);//kg por dia
        
        cow3.setNome ("Rochedo");
        cow3.setcorPelo ("Preto");
        cow3.setConsumo (15.0);//kg por dia
        
        // --------------------GALINHA-------------------------------------
        Galinha g1 = new Galinha();
        Galinha g2 = new Galinha ();
        Galinha g3 = new Galinha ();
        Galinha g4 = new Galinha ();
        Galinha g5 = new Galinha ();
        
        g1.setNome ("Catarina");    
        g1.setcorPelo ("Branco");  
        g1.setConsumo(0.10);//kg por dia  
              
        g2.setNome ("Cocó"); 
        g2.setcorPelo ("Preto");
        g2.setConsumo(0.10); //kg por dia
        
        g3.setNome ("Chiquinha"); 
        g3.setcorPelo ("Branco");
        g3.setConsumo(0.9);//kg por dia 
                
        g4.setNome ("Belinha"); 
        g4.setcorPelo ("Dourado");
        g4.setConsumo(0.10);//kg por dia   
        
        g5.setNome ("Dora"); 
        g5.setcorPelo ("Barrado");
        g5.setConsumo(0.5); //kg por dia
        
        //------------------------------CONTAS --------------------------
        
        var totalcavalo = c1.consumoMensal()+c2.consumoMensal();
        var totalgado = cow1.consumoMensal()+cow2.consumoMensal()+cow3.consumoMensal();
        var totalgalinha = g1.consumoMensal()+g2.consumoMensal()+g3.consumoMensal()+g4.consumoMensal()+g5.consumoMensal();
                
        //-----------------------------------IMPRESSÕES ----------------
        
        System.out.println("O consumo mensal do cavalo "+c1.getNome()+" é de: kg "+c1.consumoMensal());
        System.out.println("O consumo mensal da égua "+c2.getNome()+" é de: kg "+c2.consumoMensal());
        System.out.println("O total de ração para equinos a comprar no mês é de: kg " +totalcavalo);
        System.out.println(" ");
        
        System.out.println("O consumo mensal da vaca "+cow1.getNome()+" é de: kg "+cow1.consumoMensal());
        System.out.println("O consumo mensal da vaca "+cow2.getNome()+" é de: kg "+cow2.consumoMensal());
        System.out.println("O consumo mensal do boi "+cow3.getNome()+" é de : kg "+cow3.consumoMensal());
        System.out.println("O total de ração para bovinos a comprar no mês é de: kg " +totalgado);
        System.out.println(" ");
        
        System.out.println("O consumo mensal da galinha "+g1.getNome()+" é de: kg "+g1.consumoMensal());
        System.out.println("O consumo mensal da galinha "+g2.getNome()+" é de: kg "+g2.consumoMensal());
        System.out.println("O consumo mensal da galinha "+g3.getNome()+" é de: kg "+g3.consumoMensal());
        System.out.println("O consumo mensal da galinha "+g4.getNome()+" é de: kg "+g4.consumoMensal());
        System.out.println("O consumo mensal da galinha "+g5.getNome()+" é de: kg "+g5.consumoMensal());
        System.out.println("O total de ração para aves a comprar no mês é de: kg " +totalgalinha);
        System.out.println(" "); 
    }          
    
}
