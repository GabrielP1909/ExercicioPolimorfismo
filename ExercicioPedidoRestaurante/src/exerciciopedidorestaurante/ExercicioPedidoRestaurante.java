
package exerciciopedidorestaurante;

public class ExercicioPedidoRestaurante {

    public static void main(String[] args) {

        PedidoRestaurante pedido = new PedidoRestaurante(
                "Gabriel",
                "Hamburguer",
                "Refrigerante",
                45.00
        );

        pedido.setBebida("Suco");

        System.out.println("Cliente: " + pedido.getNomeCliente());
        System.out.println("Prato: " + pedido.getPrato());
        System.out.println("Bebida: " + pedido.getBebida());
        System.out.println("Valor total: R$ " + pedido.getValorTotal());
    }
}
