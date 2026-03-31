/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Sistemaacademicounifsa {

    public static void main(String[] args) {

        System.out.println("tarefa 1:");
        Aluno aluno1 = new Aluno("Maria Silva", "2024001", 8.5);
        aluno1.exibirDados();

        System.out.println("Tarefa 2:");

        System.out.println("Nota atual: " + aluno1.getNota());

        boolean resultado = aluno1.setNota(9.0);
        System.out.println("Tentei colocar 9.0 - funcionou? " + resultado);
        System.out.println("Nota agora: " + aluno1.getNota());

        resultado = aluno1.setNota(-5.0);
        System.out.println("Tentei colocar -5.0 - funcionou? " + resultado);
        System.out.println("Nota agora (nao mudou): " + aluno1.getNota());

        System.out.println("Tarefa 3:");

        System.out.println("Criando aluno com nome vazio:");
        Aluno aluno2 = new Aluno("", "2024002", 7.0);
        aluno2.exibirDados();

        System.out.println("Criando aluno com nota 15:");
        Aluno aluno3 = new Aluno("Joao", "2024003", 15.0);
        aluno3.exibirDados();

        System.out.println("Tarefa 4:");

        Alunograduacao grad1 = new Alunograduacao("Ana", "2024010", 8.0);
        grad1.exibirDados();
        grad1.verificarAprovacao();

        System.out.println();

        Alunograduacao grad2 = new Alunograduacao("Carlos", "2024011", 5.0);
        grad2.exibirDados();
        grad2.verificarAprovacao();

        System.out.println();

        Alunoposgraduacao pos1 = new Alunoposgraduacao("Prof. Lima", "2024020", 6.5);
        pos1.exibirDados();
        pos1.verificarAprovacao();
        pos1.publicarArtigo();

        System.out.println();

        Alunoposgraduacao pos2 = new Alunoposgraduacao("Dra. Santos", "2024021", 4.0);
        pos2.exibirDados();
        pos2.verificarAprovacao();
        pos2.publicarArtigo();

        System.out.println("Tarefea: 5:");

        Alunograduacao grad3 = new Alunograduacao("Lucas", "2024030", 5.0);
        System.out.println("Nota antes da revisao: " + grad3.getNota());
        grad3.verificarAprovacao();

        System.out.println("Fazendo revisao de prova...");
        grad3.ajustarNota(7.5);
        grad3.verificarAprovacao();

        System.out.println("Tentando ajuste invalido...");
        grad3.ajustarNota(20.0);

        System.out.println("Nota final de Lucas: " + grad3.getNota());
    }
}