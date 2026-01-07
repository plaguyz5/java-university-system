package model;

public class Disciplina {

    private final String nome;
    private final String codigo;
    private final int cargaHoraria;
    private final String professor;

    public Disciplina(String nome, String codigo, int cargaHoraria, String professor) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.professor = professor;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public String getProfessor() {
        return professor;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "nome='" + nome + '\'' +
                ", codigo='" + codigo + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                ", professor='" + professor + '\'' +
                '}';
    }
}
