/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Alunoposgraduacao extends Aluno {

    public Alunoposgraduacao(String nome, String matricula, double nota) {
        super(nome, matricula, nota);
    }

    public boolean verificarAprovacao() {
        if (getNota() >= 6) {
            System.out.println(getNome() + " foi APROVADO na Pos-Graduacao!");
            return true;
        } else {
            System.out.println(getNome() + " foi REPROVADO na Pos-Graduacao.");
            return false;
        }
    }

    public void publicarArtigo() {
        if (getNota() >= 6) {
            System.out.println(getNome() + " publicou um artigo cientifico!");
        } else {
            System.out.println(getNome() + " nao pode publicar artigo pois esta reprovado.");
        }
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Pos-Graduacao");
    }
}