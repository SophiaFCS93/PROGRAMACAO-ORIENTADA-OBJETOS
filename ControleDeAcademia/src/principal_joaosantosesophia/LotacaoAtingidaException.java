package principal_joaosantosesophia;

/* excecao solicitada */
//não tem métodos, apenas o construtor

public class LotacaoAtingidaException extends Exception {

    public LotacaoAtingidaException(String message) {
        super("A turma atingiu a capacidade máxima. Sugira o remanejamento do aluno para outra turma.");
    }
    
    
}
