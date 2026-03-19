/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exerciciodezpolimorfismo;

public class ExercicioDezPolimorfismo {

    public static void main(String[] args) {

        Livro livro = new Livro();
        Revista revista = new Revista();

        livro.setTitulo("Java Básico");
        livro.setAnoPublicacao(2020);
        livro.setAutor("João Silva");

        revista.setTitulo("Tech Today");
        revista.setAnoPublicacao(2023);
        revista.setEdicao(45);

        System.out.println("=== LIVRO ===");
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Ano: " + livro.getAnoPublicacao());
        System.out.println("Autor: " + livro.getAutor());

        System.out.println("\n=== REVISTA ===");
        System.out.println("Título: " + revista.getTitulo());
        System.out.println("Ano: " + revista.getAnoPublicacao());
        System.out.println("Edição: " + revista.getEdicao());
    }
}