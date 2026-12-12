# Cadastro de Usuário com Exceção Personalizada
 
Projeto simples em Java que demonstra o uso de **exceções personalizadas** (checked exceptions) e o tratamento com `try / catch / finally`.
 
O programa pede o nome e a idade do usuário e só realiza o cadastro se ele for maior de idade.
 
## Como funciona
 
1. O usuário informa o nome e a idade pelo console.
2. O método `cadastrarUsuario` valida a idade:
   - Se for **menor que 18**, lança a `IdadeInvalidaException`.
   - Caso contrário, exibe a mensagem de sucesso.
3. A `Main` trata a exceção, exibe o erro e, em qualquer caso, executa o bloco `finally`.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Main.java` | Classe principal: lê os dados e trata a exceção |
| `CadastroUsuario.java` | Contém a regra de validação de idade |
| `IdadeInvalidaException.java` | Exceção personalizada (estende `Exception`) |
