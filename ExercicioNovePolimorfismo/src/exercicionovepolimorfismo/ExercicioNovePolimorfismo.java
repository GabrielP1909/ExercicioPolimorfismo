/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicionovepolimorfismo;

public class ExercicioNovePolimorfismo {

    public static void main(String[] args) {

        Aviao aviao = new Aviao();
        Onibus onibus = new Onibus();

        aviao.setCapacidade(180);
        aviao.setVelocidade(850.0);
        aviao.setCompanhiaAerea("LATAM");

        onibus.setCapacidade(50);
        onibus.setVelocidade(80.0);
        onibus.setNumeroLinha("875A");

        System.out.println("=== AVIÃO ===");
        System.out.println("Capacidade: " + aviao.getCapacidade());
        System.out.println("Velocidade: " + aviao.getVelocidade());
        System.out.println("Companhia: " + aviao.getCompanhiaAerea());

        System.out.println("\n=== ÔNIBUS ===");
        System.out.println("Capacidade: " + onibus.getCapacidade());
        System.out.println("Velocidade: " + onibus.getVelocidade());
        System.out.println("Linha: " + onibus.getNumeroLinha());
    }
}