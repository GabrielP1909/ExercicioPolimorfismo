
package exerciciofuncionarioempresa;


public class ExercicioFuncionarioEmpresa {

    public static void main(String[] args) {

        FuncionarioEmpresa f1 = new FuncionarioEmpresa(
                "Carlos",
                "Gerente",
                5000.00,
                "Administracao"
        );

        FuncionarioEmpresa f2 = new FuncionarioEmpresa(
                "Ana",
                "Vendedora",
                2500.00,
                "Vendas"
        );

        FuncionarioEmpresa f3 = new FuncionarioEmpresa(
                "Lucas",
                "Analista",
                3500.00,
                "TI"
        );

        System.out.println("Nome: " + f1.getNome() + " | Cargo: " + f1.getCargo());
        System.out.println("Nome: " + f2.getNome() + " | Cargo: " + f2.getCargo());
        System.out.println("Nome: " + f3.getNome() + " | Cargo: " + f3.getCargo());
    }
}
