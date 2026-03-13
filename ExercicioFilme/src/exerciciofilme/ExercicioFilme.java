
package exerciciofilme;

public class ExercicioFilme {

    public static void main(String[] args) {

        Filme filme = new Filme(
                "Interestelar",
                "Christopher Nolan",
                169,
                "12 anos"
        );

        filme.setClassificacao("14 anos");

        System.out.println("Titulo: " + filme.getTitulo());
        System.out.println("Diretor: " + filme.getDiretor());
        System.out.println("Duracao: " + filme.getDuracao() + " minutos");
        System.out.println("Classificacao: " + filme.getClassificacao());
    }
}
