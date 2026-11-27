public class CadastroUsuario {

    public void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 18) {
            throw new IdadeInvalidaException("É necessário ser maior de idade");
        }
        System.out.println("O usuário " + nome + " foi cadastrado com sucesso");
    }
}