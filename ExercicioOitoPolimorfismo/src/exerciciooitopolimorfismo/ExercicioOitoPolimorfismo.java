/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exerciciooitopolimorfismo;

public class ExercicioOitoPolimorfismo {

    public static void main(String[] args) {

        Celular celular = new Celular();
        Notebook notebook = new Notebook();

        celular.setMarca("Samsung");
        celular.setModelo("Galaxy S21");
        celular.setMemoria(128);

        notebook.setMarca("Dell");
        notebook.setModelo("Inspiron");
        notebook.setProcessador("Intel i7");

        System.out.println("=== CELULAR ===");
        System.out.println("Marca: " + celular.getMarca());
        System.out.println("Modelo: " + celular.getModelo());
        System.out.println("Memória: " + celular.getMemoria() + "GB");

        System.out.println("\n=== NOTEBOOK ===");
        System.out.println("Marca: " + notebook.getMarca());
        System.out.println("Modelo: " + notebook.getModelo());
        System.out.println("Processador: " + notebook.getProcessador());
    }
}
