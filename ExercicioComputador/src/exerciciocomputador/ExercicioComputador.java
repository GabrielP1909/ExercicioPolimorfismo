
package exerciciocomputador;

public class ExercicioComputador {

    public static void main(String[] args) {

        Computador computador = new Computador(
                "Dell",
                "Intel i7",
                16,
                5000.00
        );

        computador.setPreco(4500.00);

        System.out.println("Marca: " + computador.getMarca());
        System.out.println("Processador: " + computador.getProcessador());
        System.out.println("Memoria RAM: " + computador.getMemoriaRAM());
        System.out.println("Preco: R$ " + computador.getPreco());
    }
}
