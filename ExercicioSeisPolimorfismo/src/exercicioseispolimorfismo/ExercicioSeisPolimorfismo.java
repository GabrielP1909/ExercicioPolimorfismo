/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicioseispolimorfismo;

public class ExercicioSeisPolimorfismo {

    public static void main(String[] args) {

        ProdutoEletronico eletronico = new ProdutoEletronico();
        ProdutoAlimenticio alimenticio = new ProdutoAlimenticio();

        eletronico.setNome("TV");
        eletronico.setPreco(2500.0);
        eletronico.setVoltagem(220);

        alimenticio.setNome("Chocolate");
        alimenticio.setPreco(10.0);
        alimenticio.setDataValidade("10/12/2026");

        System.out.println("=== ELETRÔNICO ===");
        System.out.println("Nome: " + eletronico.getNome());
        System.out.println("Preço: " + eletronico.getPreco());
        System.out.println("Voltagem: " + eletronico.getVoltagem());

        System.out.println("\n=== ALIMENTÍCIO ===");
        System.out.println("Nome: " + alimenticio.getNome());
        System.out.println("Preço: " + alimenticio.getPreco());
        System.out.println("Validade: " + alimenticio.getDataValidade());
    }
}
