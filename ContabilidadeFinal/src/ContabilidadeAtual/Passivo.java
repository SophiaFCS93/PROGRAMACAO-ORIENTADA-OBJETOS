

package ContabilidadeAtual;

/* Os passivos na economia são a representação das obrigações de uma instituição. Os exemplos que podemos citar são: 
Impostos a recolher, salários a pagar, fornecedores a pagar, enfim, são as obrigações que uma empresa tem para com terceiros.*/

public interface Passivo {
    
    public static final double SALARIO =  1320;
    //A Medida Provisória 1172/23 reajusta o salário mínimo para R$ 1.320 a partir de 1º de maio de 2023. 
    //O valor diário corresponderá a R$ 44, e o valor horário, a R$ 6. Contudo o diagrama de classe pede para considerarmos o valor de R$65,00/hora
    
    public static final double HORA = 65;
    
    public abstract double getValorAPagar(int diaPagto, int mesPagto);
    //unico metodo que a classe possui
    
}

/* A interface é um recurso muito utilizado em Java, bem como na maioria das linguagens orientadas a objeto, para “obrigar” 
a um determinado grupo de classes a ter métodos ou propriedades em comum para existir em um determinado contexto, contudo os 
métodos podem ser implementados em cada classe de uma maneira diferente. Pode-se dizer, a grosso modo, que uma interface é um 
contrato que quando assumido por uma classe deve ser implementado. 

Dentro das interfaces existem somente assinaturas de métodos e propriedades, cabendo à classe que a utilizará realizar a 
implementação das assinaturas, dando comportamentos práticos aos métodos.

Para realizar a chamada/referência a uma interface por uma determinada classe, é necessário adicionar a palavra-chave IMPLEMENTS ao final 
da assinatura da classe que irá implementar a interface escolhida. Sintaxe: public class nome_classe implements nome_interface

Ao contrário da herança que limita uma classe a herdar somente uma classe pai por vez, é possível que uma classe implemente 
varias interfaces ao mesmo tempo.

- Como em Java não existe herança múltipla, a interface passa a ser uma alternativa.

*/
