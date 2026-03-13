
package exercicioalunocurso;

public class ExercicioAlunoCurso {

    public static void main(String[] args) {

        AlunoCurso aluno1 = new AlunoCurso(
                "Gabriel",
                "Engenharia de Software",
                3,
                "2024001"
        );

        AlunoCurso aluno2 = new AlunoCurso(
                "Lucas",
                "Engenharia de Software",
                2,
                "2024002"
        );

        System.out.println("Nome: " + aluno1.getNome() + " | Curso: " + aluno1.getCurso());
        System.out.println("Nome: " + aluno2.getNome() + " | Curso: " + aluno2.getCurso());
    }
}
