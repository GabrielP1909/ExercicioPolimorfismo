
package exerciciolivrobiblioteca;


public class ExercicioLivroBiblioteca {

    public static void main(String[] args) {

        LivroBiblioteca livro = new LivroBiblioteca(
                "Dom Casmurro",
                "Machado de Assis",
                256,
                1899
        );

        livro.setAnoPublicacao(1900);

        System.out.println("Titulo: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Numero de paginas: " + livro.getNumeroPaginas());
        System.out.println("Ano de publicacao: " + livro.getAnoPublicacao());
    }
}