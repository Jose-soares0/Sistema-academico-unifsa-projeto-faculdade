/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
public class Professorefetivo extends Professor {

    public Professorefetivo(String nome, String matriculaFuncional, double salario) {
        super(nome, matriculaFuncional, salario);
    }

    @Override
    public void exibirDados() {
        System.out.println("=== Professor Efetivo ===");
        super.exibirDados();
    }
}