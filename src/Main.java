import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Qual o seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Qual a sua idade: ");
        int idade = sc.nextInt();

        try {
            verificarIdade(nome,idade);
        } catch (IdadeInvalidaException e) {
            throw new RuntimeException(e);
        }finally {
            System.out.println("Processo de cadastro finalizado com sucesso!");
        }

    }

    public static void verificarIdade(String nome, int idade) throws IdadeInvalidaException{
        if(idade <18){
            throw new IdadeInvalidaException("É necessario se maior de idade");
        } else {
            System.out.println("O usuario "+nome+" foir cadastrado com sucesso");
        }
    }
}
