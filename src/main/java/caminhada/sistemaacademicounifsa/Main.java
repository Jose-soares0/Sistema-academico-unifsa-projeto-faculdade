/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("TAREFA 1");
        Alunograduacao aluno1 = new Alunograduacao("Maria Silva", "2024001", 8.5);
        aluno1.exibirDados();

        System.out.println("TAREFA 2");
        System.out.println("Nota atual: " + aluno1.getNota());
        boolean resultado = aluno1.setNota(9.0);
        System.out.println("Tentei colocar 9.0 - funcionou? " + resultado);
        resultado = aluno1.setNota(-5.0);
        System.out.println("Tentei colocar -5.0 - funcionou? " + resultado);

        System.out.println("TAREFA 3 ");
        Alunograduacao aluno2 = new Alunograduacao("", "2024002", 7.0);
        aluno2.exibirDados();
        Alunograduacao aluno3 = new Alunograduacao("Joao", "2024003", 15.0);
        aluno3.exibirDados();

        System.out.println("TAREFA 4");
        Alunograduacao grad1 = new Alunograduacao("Ana", "2024010", 8.0);
        grad1.verificarAprovacao();
        Alunograduacao grad2 = new Alunograduacao("Carlos", "2024011", 5.0);
        grad2.verificarAprovacao();
        Alunoposgraduacao pos1 = new Alunoposgraduacao("Prof. Lima", "2024020", 6.5);
        pos1.verificarAprovacao();
        pos1.publicarArtigo();

        System.out.println("TAREFA 5");
        Alunograduacao grad3 = new Alunograduacao("Lucas", "2024030", 5.0);
        grad3.ajustarNota(7.5);
        grad3.verificarAprovacao();
        grad3.ajustarNota(20.0);

        System.out.println("TAREFA 6");
        Professor prof = new Professor("Dr. Souza", "PROF-001", 5000.0);
        prof.exibirDados();
        prof.aumentarSalario(800.0);
        prof.aumentarSalario(-200.0);

        System.out.println("TAREFA 7");
        Professorefetivo efetivo = new Professorefetivo("Dra. Carla", "PROF-002", 7000.0);
        efetivo.exibirDados();
        efetivo.aumentarSalario(1000.0);

        Professortemporario temporario = new Professortemporario("Prof. Ramos", "PROF-003", 3500.0, 12);
        temporario.exibirDados();
        temporario.aumentarSalario(500.0);
        temporario.encerrarContrato();
        temporario.aumentarSalario(500.0);

        System.out.println("TAREFA 8");
        Alunograduacao a1 = new Alunograduacao("Beatriz", "2024040", 9.0);
        Alunograduacao a2 = new Alunograduacao("Fernando", "2024041", 6.5);

        Disciplina disciplina = new Disciplina("Algoritmos", efetivo);
        disciplina.adicionarAluno(a1);
        disciplina.adicionarAluno(a2);
        disciplina.adicionarAluno(a1);
        disciplina.listarAlunos();

        System.out.println("TAREFA 9 ");
        Alunograduacao g = new Alunograduacao("Paulo", "2024050", 7.0);
        Alunoposgraduacao p = new Alunoposgraduacao("Dra. Marta", "2024051", 5.5);
        g.verificarAprovacao();
        p.verificarAprovacao();
    }
}