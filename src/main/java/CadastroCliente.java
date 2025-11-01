/**
 * Atividade Prática – Tratamento de Exceções em Java
 * Professor: Thalles Bruno Gonçalves.
 * Aluno: Diony Tarso Ferreira Filho.
 * Classe responsável por gerênciar o cadastro de clientes.
 * Lança exceções se as regras de negócio não forem atendidas.
 */
public class CadastroCliente {

    /**
     * Tenta cadastrar um novo cliente.
     * @param nome O nome do cliente.
     * @param idade A idade do cliente.
     * @throws DadosInvalidosException Se o nome for nulo/vazio ou a idade for menor que 18.
     */
    public void cadastrar(String nome, int idade) throws DadosInvalidosException {

        // Verificação 1: Validação do nome
        // Usamos .trim() para remover espaços em branco antes de verificar se está vazio
        if (nome == null || nome.trim().isEmpty()) {
            // Lança a exceção personalizada
            throw new DadosInvalidosException("O nome do cliente não pode ser nulo ou vazio.");
        }

        // Verificação 2: Validação da idade
        if (idade < 18) {
            // Lança a exceção personalizada
            throw new DadosInvalidosException("A idade do cliente deve ser 18 anos ou mais. Idade informada: " + idade);
        }

        // Se passar por ambas as verificações, o cadastro é bem-sucedido
        System.out.println("Cliente cadastrado com sucesso: " + nome + ", Idade: " + idade);
    }
}
