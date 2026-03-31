/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Alunograduacao extends Aluno {

    public Alunograduacao(String nome, String matricula, double nota) {
        super(nome, matricula, nota);
    }

    public boolean verificarAprovacao() {
        if (getNota() >= 7) {
            System.out.println(getNome() + " foi APROVADO na Graduacao!");
            return true;
        } else {
            System.out.println(getNome() + " foi REPROVADO na Graduacao.");
            return false;
        }
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Graduacao");
        System.out.println("======================");
    }
}