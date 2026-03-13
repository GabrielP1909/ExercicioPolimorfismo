package exerciciousuariosistema;

import java.util.Scanner;

public class ExercicioUsuarioSistema {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite o email: ");
        String email = sc.nextLine();

        String senha;
        while (true) {
            System.out.print("Digite a senha (minimo 6 caracteres): ");
            senha = sc.nextLine();
            if (senha.length() >= 6) {
                break;
            }
            System.out.println("Senha invalida, tente novamente.");
        }

        System.out.print("Digite o nivel de acesso: ");
        String nivelAcesso = sc.nextLine();

        UsuarioSistema usuario = new UsuarioSistema(nome, email, senha, nivelAcesso);

        System.out.println();
        System.out.println("Usuario criado:");
        System.out.println("Nome: " + usuario.getNome());
        System.out.println("Email: " + usuario.getEmail());
        System.out.println("Senha: " + usuario.getSenha());
        System.out.println("Nivel de acesso: " + usuario.getNivelAcesso());

        sc.close();
    }
}
