/**
 * Atividade Prática – Tratamento de Exceções em Java
 * Professor: Thalles Bruno Gonçalves.
 * Aluno: Diony Tarso Ferreira Filho.
 * Classe principal para testar o tratamento de exceções
 * das operações financeiras e de cadastro.
 */

public class AppFinanceiro {

    /**
     * Calcula a divisão de dois números.
     * @param a O numerador.
     * @param b O denominador.
     * @return O resultado da divisão.
     * @throws ArithmeticException Se o denominador (b) for zero.
     */
    public double calcularDivisao(double a, double b) throws ArithmeticException {
        if (b == 0) {
            // Em Java, a divisão de 'double' por zero resulta em "Infinity", não em exceção.
            // Para cumprir o requisito de capturar ArithmeticException,
            // vamos lançá-la manualmente.
            throw new ArithmeticException("Tentativa de divisão por zero não permitida.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        AppFinanceiro app = new AppFinanceiro();
        CadastroCliente cadastro = new CadastroCliente();

        // --- Teste 1: Divisão (com try-catch-finally) ---
        System.out.println("--- Teste 1: Operação de Divisão ---");
        try {
            System.out.println("Tentando 10.0 / 2.0...");
            double res1 = app.calcularDivisao(10.0, 2.0);
            System.out.println("Resultado: " + res1); // Esperado: 5.0

            System.out.println("\nTentando 10.0 / 0.0...");
            double res2 = app.calcularDivisao(10.0, 0.0); // Vai lançar a exceção
            System.out.println("Resultado: " + res2); // Esta linha não será executada

        } catch (ArithmeticException e) {
            System.out.println("ERRO NA DIVISÃO: " + e.getMessage());
        } finally {
            // Requisito: usar o 'finally' em pelo menos um dos testes.
            System.out.println("-> Operação de divisão finalizada com sucesso.");
        }

        // --- Teste 2: Cadastro de Cliente (Válido) ---
        System.out.println("\n--- Teste 2: Cadastro de Cliente (Válido) ---");
        try {
            System.out.println("Tentando cadastrar 'Cliente Válido', 30 anos...");
            cadastro.cadastrar("Cliente Válido", 30); // Esperado: Sucesso
        } catch (DadosInvalidosException e) {
            System.out.println("ERRO DE CADASTRO: " + e.getMessage());
        }

        // --- Teste 3: Cadastro de Cliente (Idade Inválida) ---
        System.out.println("\n--- Teste 3: Cadastro de Cliente (Idade Inválida) ---");
        try {
            System.out.println("Tentando cadastrar 'Menor de Idade', 17 anos...");
            cadastro.cadastrar("Menor de Idade", 17); // Vai lançar a exceção
        } catch (DadosInvalidosException e) {
            System.out.println("ERRO DE CADASTRO: " + e.getMessage());
        }

        // --- Teste 4: Cadastro de Cliente (Nome Inválido) ---
        System.out.println("\n--- Teste 4: Cadastro de Cliente (Nome Inválido) ---");
        try {
            System.out.println("Tentando cadastrar cliente com nome nulo...");
            cadastro.cadastrar(null, 25); // Vai lançar a exceção
        } catch (DadosInvalidosException e) {
            System.out.println("ERRO DE CADASTRO: " + e.getMessage());
        }
    }
}
