
package exerciciodoispolimorfismo;


public class ExercicioDoisPolimorfismo {

  public static void main(String[] args) {

        Gerente gerente = new Gerente();

        gerente.setNome("Gabriel");
        gerente.setSalario(5000.0);
        gerente.setDepartamento("TI");

        System.out.println("Nome: " + gerente.getNome());
        System.out.println("Salário: " + gerente.getSalario());
        System.out.println("Departamento: " + gerente.getDepartamento());
    }
}