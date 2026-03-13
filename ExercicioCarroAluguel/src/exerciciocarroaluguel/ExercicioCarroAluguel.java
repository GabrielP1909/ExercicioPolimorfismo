
package exerciciocarroaluguel;

public class ExercicioCarroAluguel {

    public static void main(String[] args) {

        CarroAluguel carro = new CarroAluguel(
                "Civic",
                "Honda",
                2022,
                550.00
        );

        carro.setValorDiaria(650.00);

        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Ano: " + carro.getAno());
        System.out.println("Valor da diaria: R$ " + carro.getValorDiaria());
    }
}