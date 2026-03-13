
package exerciciosmartphone;

public class ExercicioSmartphone {

    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
                "Galaxy S23",
                "Samsung",
                128,
                4500.00
        );

        Smartphone s2 = new Smartphone(
                "iPhone 17",
                "Apple",
                128,
                7500.00
        );

        s2.setArmazenamento(1);

        System.out.println("Modelo: " + s1.getModelo());
        System.out.println("Fabricante: " + s1.getFabricante());
        System.out.println("Armazenamento: " + s1.getArmazenamento() + "GB");
        System.out.println("Preco: R$ " + s1.getPreco());

        System.out.println();

        System.out.println("Modelo: " + s2.getModelo());
        System.out.println("Fabricante: " + s2.getFabricante());
        System.out.println("Armazenamento: " + s2.getArmazenamento() + "TB");
        System.out.println("Preco: R$ " + s2.getPreco());
    }
}