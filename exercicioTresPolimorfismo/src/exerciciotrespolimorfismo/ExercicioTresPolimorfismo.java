
package exerciciotrespolimorfismo;


public class ExercicioTresPolimorfismo {

     public static void main(String[] args) {

        Cachorro cachorro = new Cachorro();
        Gato gato = new Gato();

        cachorro.setNome("Rex");
        cachorro.setIdade(3);

        gato.setNome("Mimi");
        gato.setIdade(2);

        System.out.println("Cachorro:");
        System.out.println("Nome: " + cachorro.getNome());
        System.out.println("Idade: " + cachorro.getIdade());
        cachorro.emitirSom();

        System.out.println("\nGato:");
        System.out.println("Nome: " + gato.getNome());
        System.out.println("Idade: " + gato.getIdade());
        gato.emitirSom();
    }
}