
package exercicioumpolimorfismo;

public class ExercicioUmPolimorfismo {

    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.setNome("Gabriel");
        aluno.setIdade(16);
        aluno.setMatricula("2026001");
        aluno.setCurso("Desenvolvimento de Sistemas");

        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso());
    }
}