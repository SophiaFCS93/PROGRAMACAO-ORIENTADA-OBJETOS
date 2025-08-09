/*
modalidades de ginástica
 */
package principal_joaosantosesophia;

import java.util.ArrayList;
import java.util.List;

public class Modalidades {
    private String nome;
    private List<Turma> turmas;

    public Modalidades(String nome) {
        this.nome = nome;
        this.turmas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void adicionarTurma(Turma turma) {
        turmas.add(turma);
    }

    public List<Turma> getTurmas() {
        return turmas;
    
    }
    
}
