/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exerciciocincopolimorfismo;

public class ExercicioCincoPolimorfismo {

    public static void main(String[] args) {

        Professor professor = new Professor();
        Aluno aluno = new Aluno();

        professor.setNome("Carlos");
        professor.setCpf("123.456.789-00");
        professor.setDisciplina("Matemática");

        aluno.setNome("Gabriel");
        aluno.setCpf("987.654.321-00");
        aluno.setMatricula("2026002");

        System.out.println("=== PROFESSOR ===");
        System.out.println("Nome: " + professor.getNome());
        System.out.println("CPF: " + professor.getCpf());
        System.out.println("Disciplina: " + professor.getDisciplina());

        System.out.println("\n=== ALUNO ===");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("Matrícula: " + aluno.getMatricula());
    }
}