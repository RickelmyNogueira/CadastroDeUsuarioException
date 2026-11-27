import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual o seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Qual a sua idade: ");
        int idade = sc.nextInt();

        CadastroUsuario cadastro = new CadastroUsuario();

        try {
            cadastro.cadastrarUsuario(nome, idade);
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Processo de cadastro finalizado!");
        }

        sc.close();
    }
}