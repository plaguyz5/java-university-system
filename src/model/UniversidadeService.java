package service;

import model.Aluno;
import model.Disciplina;
import model.Matricula;

import java.util.ArrayList;
import java.util.List;

public class UniversidadeService {

    private final List<Aluno> alunos = new ArrayList<>();
    private final List<Disciplina> disciplinas = new ArrayList<>();
    private final List<Matricula> matriculas = new ArrayList<>();

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    public Aluno buscarAlunoPorMatricula(String matricula) {
        return alunos.stream()
                .filter(a -> a.getMatricula().equals(matricula))
                .findFirst()
                .orElse(null);
    }

    public Disciplina buscarDisciplinaPorCodigo(String codigo) {
        return disciplinas.stream()
                .filter(d -> d.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    public void matricular(Aluno aluno, Disciplina disciplina) {
        matriculas.add(new Matricula(aluno, disciplina));
    }

    public void listarAlunos() {
        alunos.forEach(System.out::println);
    }

    public void listarDisciplinas() {
        disciplinas.forEach(System.out::println);
    }

    public void listarMatriculas() {
        matriculas.forEach(System.out::println);
    }
}
