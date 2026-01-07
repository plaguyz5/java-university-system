import model.Aluno;
import service.UniversidadeService;
import model.Disciplina;

import java.text.SimpleDateFormat;

public class Main {

    public static void main(String[] args) throws Exception {
        UniversidadeService universidade = new UniversidadeService();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Aluno aluno1 = new Aluno("João Silva", "2025001", "Engenharia", sdf.parse("15/03/2003"));
        Aluno aluno2 = new Aluno("Maria Souza", "2025002", "Medicina", sdf.parse("22/07/2002"));

        universidade.adicionarAluno(aluno1);
        universidade.adicionarAluno(aluno2);

        Disciplina mat = new Disciplina("Matemática", "MAT101", 60, "Prof. Carlos");
        Disciplina bio = new Disciplina("Biologia", "BIO101", 45, "Prof. Ana");

        universidade.adicionarDisciplina(mat);
        universidade.adicionarDisciplina(bio);

        universidade.matricular(aluno1, mat);
        universidade.matricular(aluno1, bio);
        universidade.matricular(aluno2, bio);

        universidade.listarAlunos();
        universidade.listarDisciplinas();
        universidade.listarMatriculas();
    }
}
