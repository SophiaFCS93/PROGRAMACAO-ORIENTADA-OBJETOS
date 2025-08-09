
package dominio;

/*DecifragemInvalidaException – classe que estende a classe Exception;  */
//essa classe estende a classe Exception e tem apenas um construtor, que chama o construtor da Exception


public class DecifragemInvalidaException extends Exception {
    
    public DecifragemInvalidaException(){
        super("Não está correta a decifragem realizada!!");
    }
} 

//----------- construção do metodo que extebde a classe exception é sempre dessa forma: 
/* public class DecifragemInvalidaException extends Exception {
    
    public DecifragemInvalidaException(){
        super("Não está correta a decifragem realizada!!");
    }
}*/
