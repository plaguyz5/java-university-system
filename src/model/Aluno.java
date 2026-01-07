package model;

import java.util.Date;

public class Aluno {

    private final String nome;
    private final String matricula;
    private final String curso;
    private final Date dataNascimento;

    public Aluno(String nome, String matricula, String curso, Date dataNascimento) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", curso='" + curso + '\'' +
                ", dataNascimento=" + dataNascimento +
                '}';
    }
}
