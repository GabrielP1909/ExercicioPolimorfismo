/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exerciciosetepolimorfismo;

public class ExercicioSetePolimorfismo {

    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente();
        ContaPoupanca cp = new ContaPoupanca();

        cc.setNumeroConta("12345");
        cc.setSaldo(1000.0);
        cc.setLimite(500.0);

        cp.setNumeroConta("67890");
        cp.setSaldo(2000.0);
        cp.setTaxaRendimento(0.05);

        System.out.println("=== CONTA CORRENTE ===");
        System.out.println("Número: " + cc.getNumeroConta());
        System.out.println("Saldo: " + cc.getSaldo());
        System.out.println("Limite: " + cc.getLimite());

        System.out.println("\n=== CONTA POUPANÇA ===");
        System.out.println("Número: " + cp.getNumeroConta());
        System.out.println("Saldo: " + cp.getSaldo());
        System.out.println("Taxa de Rendimento: " + cp.getTaxaRendimento());
    }
}
