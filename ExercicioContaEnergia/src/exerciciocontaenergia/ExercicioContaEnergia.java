
package exerciciocontaenergia;

public class ExercicioContaEnergia {

    public static void main(String[] args) {

        ContaEnergia conta = new ContaEnergia(
                "Gabriel",
                "123456",
                250,
                180.50
        );

        conta.setConsumoKwh(300);

        System.out.println("Cliente: " + conta.getNomeCliente());
        System.out.println("Numero da instalacao: " + conta.getNumeroInstalacao());
        System.out.println("Consumo (Kwh): " + conta.getConsumoKwh());
        System.out.println("Valor da conta: R$ " + conta.getValorConta());
    }
}
