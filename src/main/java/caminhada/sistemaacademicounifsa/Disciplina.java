/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
import java.util.ArrayList;

public class Disciplina {

    private String nome;
    private Professor professor;
    private ArrayList<Aluno> alunos;

    public Disciplina(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        for (Aluno a : alunos) {
            if (a.getMatricula().equals(aluno.getMatricula())) {
                System.out.println("Aluno " + aluno.getNome() + " ja esta cadastrado nessa disciplina.");
                return;
            }
        }
        alunos.add(aluno);
        System.out.println("Aluno " + aluno.getNome() + " adicionado com sucesso.");
    }

    public void listarAlunos() {
        System.out.println("=== Disciplina: " + nome + " ===");
        System.out.println("Professor: " + professor.getNome());
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (Aluno a : alunos) {
                System.out.println("- " + a.getNome() + " | Matricula: " + a.getMatricula() + " | Nota: " + a.getNota());
            }
        }
    }

    public String getNome() { return nome; }
    public Professor getProfessor() { return professor; }
}