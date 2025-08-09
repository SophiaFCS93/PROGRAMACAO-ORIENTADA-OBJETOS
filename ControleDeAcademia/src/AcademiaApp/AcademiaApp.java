
//projeto elaborado pelos alunos João Santos e Sophia Silva

//outras modalidades que pensamos: trampolim, ginastica artistica e alongamento

package AcademiaApp;

import principal_joaosantosesophia.Aluno;
import principal_joaosantosesophia.LotacaoAtingidaException;
import principal_joaosantosesophia.Modalidades;
import principal_joaosantosesophia.Professor;
import principal_joaosantosesophia.Turma;

public class AcademiaApp {
    public static void main(String[] args) {
        // Criação de modalidades, professores e turmas
        Modalidades yoga = new Modalidades ("Yoga");
        Professor profYoga = new Professor("João");
        Turma turmaYoga = new Turma("Segunda-feira às 18:00", 04, profYoga);

        // Inscrição de alunos
        Aluno aluno1 = new Aluno("Dave Mustaine");
        Aluno aluno2 = new Aluno("Amy Lee");
        Aluno aluno3 = new Aluno ("Billy Joe" );
        Aluno aluno4 = new Aluno("Jorge Vercilo");
        Aluno aluno5 = new Aluno("Emicida");
        Aluno aluno6 = new Aluno ("Mano Brown" );

        try {
            turmaYoga.inscreverAluno(aluno1);
            turmaYoga.inscreverAluno(aluno2);
            turmaYoga.inscreverAluno(aluno3);
            turmaYoga.inscreverAluno(aluno4);
            turmaYoga.inscreverAluno(aluno5);
            turmaYoga.inscreverAluno(aluno6);
            
        } catch (LotacaoAtingidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } 
        
        // Visualização de detalhes da turma
        System.out.println("");
        System.out.println("**************************************");
        System.out.println("YOGA CLASS");
        System.out.println("Horário: " + turmaYoga.getHorario());
        System.out.println("Professor: " + turmaYoga.getProfessor().getNome());
        System.out.println("Alunos inscritos: " + turmaYoga.getAlunosInscritos().size());
        System.out.println("Capacidade máxima:" + turmaYoga.getCapacidadeMaxima());
        }

}