/**
 * Atividade Prática – Tratamento de Exceções em Java
 * Professor: Thalles Bruno Gonçalves.
 * Aluno: Diony Tarso Ferreira Filho.
 * Exceção personalizada para tratar erros de validação de dados.
 * Herda de Exception, o que a torna uma "checked exception" (exceção checada).
 */

public class DadosInvalidosException extends Exception {

    /**
     * Construtor que recebe a mensagem de erro específica.
     * @param mensagem A descrição do erro que ocorreu.
     */
    public DadosInvalidosException(String mensagem) {
        // Passa a mensagem para o construtor da superclasse (Exception)
        super(mensagem);
    }
}
