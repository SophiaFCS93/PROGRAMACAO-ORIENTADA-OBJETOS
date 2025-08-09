
package principal_joaosantosesophia;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String horario;
    private int capacidadeMaxima;
    private Professor professor;
    private List<Aluno> alunosInscritos;
    
    //metodo construtor
    public Turma(String horario, int capacidadeMaxima, Professor professor) {
        this.horario = horario;
        this.capacidadeMaxima = capacidadeMaxima;
        this.professor = professor;
        this.alunosInscritos = new ArrayList<>();
    }

    public void inscreverAluno(Aluno aluno) throws LotacaoAtingidaException { // lança a exceção
        if (alunosInscritos.size() >= capacidadeMaxima) { //se a quantidade de alunos inscritos for maior do que a capacidade maxima, lança exceção
            throw new LotacaoAtingidaException("A turma atingiu a capacidade máxima. Sugira o remanejamento do aluno para outra turma.");
        }
        alunosInscritos.add(aluno);
    }

    public List<Aluno> getAlunosInscritos() {
        return alunosInscritos;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}
