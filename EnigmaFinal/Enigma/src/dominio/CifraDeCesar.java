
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
            String retorno = "";

            for(int i=0; i< mensagem.length(); i++){
                String letraCifrada = chave.cifraLetra(String.valueOf(mensagem.charAt(i)));
                retorno += letraCifrada;
            }

            return retorno;
        }

        public String decifrar(String mensagemCifrada) throws DecifragemInvalidaException{
            String retorno = "";

            try {

                for (int i = 0; i < mensagemCifrada.length(); i++) {
                    String letraCifrada = chave.decifraLetra(String.valueOf(mensagemCifrada.charAt(i)));
                    retorno += letraCifrada;
                }
            } catch (Exception e) {
                throw new DecifragemInvalidaException();
            }

            return retorno;
        }

        public void validarFrases(String mensagemCifrada, String tentativaUsuario) throws DecifragemInvalidaException {
             String mensagemDecifrada = this.decifrar(mensagemCifrada);

             if (!mensagemDecifrada.equals(tentativaUsuario)) {
                 throw  new DecifragemInvalidaException();
             }
        }
}