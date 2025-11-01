Atividade Prática – Tratamento de Exceções em Java

Este projeto implementa um sistema financeiro simples para demonstrar o uso de tratamento de exceções em Java, conforme solicitado na atividade.

O objetivo é lidar com erros de tempo de execução, como divisão por zero e entrada de dados inválidos, de forma controlada, garantindo a robustez do programa.

Funcionalidades Implementadas

AppFinanceiro.java:

Contém o método main que executa todos os testes.

Possui o método calcularDivisao(a, b) que lança uma ArithmeticException se b for zero.

Utiliza try-catch-finally para testar a divisão e capturar a exceção.

Utiliza try-catch para testar o cadastro de clientes.

CadastroCliente.java:

Contém o método cadastrar(nome, idade).

Este método throws DadosInvalidosException, indicando que pode lançar essa exceção.

Lança a exceção personalizada DadosInvalidosException se o nome for nulo/vazio ou se a idade for menor que 18.

DadosInvalidosException.java:

Uma exceção checada (checked exception) personalizada que herda de Exception.

Possui um construtor que recebe a mensagem de erro específica.

⚙️ Como Executar

Clone este repositório.

Compile todos os arquivos .java em um ambiente Java (ex: javac *.java).

Execute a classe principal: java AppFinanceiro

O console exibirá o resultado dos testes, demonstrando a captura das exceções.

🖥️ Saída Esperada no Console

--- Teste 1: Operação de Divisão ---
Tentando 10.0 / 2.0...
Resultado: 5.0

Tentando 10.0 / 0.0...
ERRO NA DIVISÃO: Tentativa de divisão por zero não permitida.
-> Operação de divisão finalizada com sucesso.

--- Teste 2: Cadastro de Cliente (Válido) ---
Tentando cadastrar 'Cliente Válido', 30 anos...
Cliente cadastrado com sucesso: Cliente Válido, Idade: 30

--- Teste 3: Cadastro de Cliente (Idade Inválida) ---
Tentando cadastrar 'Menor de Idade', 17 anos...
ERRO DE CADASTRO: A idade do cliente deve ser 18 anos ou mais. Idade informada: 17

--- Teste 4: Cadastro de Cliente (Nome Inválido) ---
Tentando cadastrar cliente com nome nulo...
ERRO DE CADASTRO: O nome do cliente não pode ser nulo ou vazio.
