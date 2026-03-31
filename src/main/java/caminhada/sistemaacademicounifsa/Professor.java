/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Professor {

    private String nome;
    private String matriculaFuncional;
    private double salario;

    public Professor(String nome, String matriculaFuncional, double salario) {
        this.nome = nome;
        this.matriculaFuncional = matriculaFuncional;

        if (salario < 0) {
            System.out.println("AVISO: salario invalido! Colocando 0 como padrao.");
            this.salario = 0;
        } else {
            this.salario = salario;
        }
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matriculaFuncional);
        System.out.println("Salario: R$ " + salario);
    }

    public double getSalario() {
        return salario;
    }

    public void aumentarSalario(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: o valor do aumento precisa ser positivo.");
        } else {
            salario += valor;
            System.out.println("Aumento aplicado! Novo salario: R$ " + salario);
        }
    }

    public String getNome() { return nome; }
    public String getMatriculaFuncional() { return matriculaFuncional; }

    public void setNome(String nome) { this.nome = nome; }
    public void setMatriculaFuncional(String matriculaFuncional) { this.matriculaFuncional = matriculaFuncional; }
}