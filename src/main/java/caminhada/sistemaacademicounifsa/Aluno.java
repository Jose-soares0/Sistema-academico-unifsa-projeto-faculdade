/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caminhada.sistemaacademicounifsa;

/**
 *
 * @author joses
 */
// Classe principal do trabalho - Tarefa 1, 2, 3 e 5
// Aprendi que classe é tipo uma "forma" pra criar objetos
// Professor falou que atributo é as caracteristicas do objeto

public class Aluno {

    private String nome;
    private String matricula;
    private double nota;

    public Aluno(String nome, String matricula, double nota) {

        if (nome == null || nome.equals("")) {
            this.nome = "Sem nome";  
        } else {
            this.nome = nome;
        }

          this.matricula = matricula;

        if (nota < 0 || nota > 10) {
            System.out.println("AVISO: nota invalida! Colocando 0 como padrao.");
            this.nota = 0;  
        } else {
            this.nota = nota;
        }
    }

    public void exibirDados() {
        System.out.println("Dados do Aluno:");
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Nota: " + nota);
    }

    public double getNota() {
        return nota;
    }

    public boolean setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;  
            return true;       
        } else {
            return false;     
        }
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void ajustarNota(double novaNota) {
        boolean funcionou = setNota(novaNota);

        if (funcionou) {
            System.out.println("Nota ajustada com sucesso! Nova nota: " + novaNota);
        } else {
            System.out.println("Erro: nota " + novaNota + " e invalida. Precisa ser entre 0 e 10.");
        }
    }
}
    
    

