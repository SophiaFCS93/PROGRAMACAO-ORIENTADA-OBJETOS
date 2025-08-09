
package dominio;

/*DecifragemInvalidaException – classe que estende a classe Exception;  */
//essa classe estende a classe Exception e tem apenas um construtor, que chama o construtor da Exception


public class DecifragemInvalidaException extends Exception {
    
    public DecifragemInvalidaException(){
        super("Não está correta a decifragem realizada!!");
    }
} 

//----------- construção do metodo 
/* public class nome_da_classe_Exception extends Exception {
    
    public nome_da_classe_Exception(){
        super("mensagem");
    }
}*/