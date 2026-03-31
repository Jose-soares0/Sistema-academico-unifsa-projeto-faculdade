/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Professortemporario extends Professor {

    private int duracaoContrato;
    private boolean contratoEncerrado;

    public Professortemporario(String nome, String matriculaFuncional, double salario, int duracaoContrato) {
        super(nome, matriculaFuncional, salario);
        this.duracaoContrato = duracaoContrato;
        this.contratoEncerrado = false;
    }

    public void encerrarContrato() {
        contratoEncerrado = true;
        System.out.println("Contrato de " + getNome() + " encerrado.");
    }

    @Override
    public void aumentarSalario(double valor) {
        if (contratoEncerrado) {
            System.out.println("Erro: contrato encerrado. Nao e possivel aumentar o salario de " + getNome() + ".");
        } else {
            super.aumentarSalario(valor);
        }
    }

    @Override
    public void exibirDados() {
        System.out.println("Professor Temporario ");
        super.exibirDados();
        System.out.println("Duracao do contrato: " + duracaoContrato + " meses");
        System.out.println("Contrato encerrado: " + (contratoEncerrado ? "Sim" : "Nao"));
    }

    public int getDuracaoContrato() { return duracaoContrato; }
    public boolean isContratoEncerrado() { return contratoEncerrado; }
}