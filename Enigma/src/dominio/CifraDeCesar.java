
package dominio;

/*CifraDeCesar – classe que implementa os métodos para cifrar e decifrar mensagens, conforme algoritmo específico; */

public class CifraDeCesar {
    
    //atibutos
    private Chave chave;
    
    //metodos construtores
    
     public CifraDeCesar() {
        this.chave = chave;
    }
     
     public CifraDeCesar(Chave chave) {
        this.chave = chave;
    }

    //metodo getter e setter 
    public Chave getChave() {
        return chave;
    }

    public void setChave(Chave chave) {
        this.chave = chave;
    }
    
    //metodos necessários
    public String cifrar(String mensagem){
            String retorno = null;

            return retorno;
        }


        public String decifrar(String mensagem) throws DecifragemInvalidaException{
            String retorno = null;
            boolean decifrou = false;
            if (!decifrou){
                throw new DecifragemInvalidaException();
            }

            return retorno;
        }
}
