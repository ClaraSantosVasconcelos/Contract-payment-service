📄 Contract Installment Processor

Projeto em Java desenvolvido para simular o processamento de contratos com parcelamento, aplicando juros e taxas de pagamento de acordo com um serviço de pagamento online.

O projeto foi construído com foco em Programação Orientada a Objetos, boas práticas de design e organização em camadas, sendo ideal para fins educacionais e portfólio.

🧠 Objetivo do Projeto

Demonstrar, na prática, conceitos fundamentais de Java e engenharia de software, como:

Modelagem de domínio

Separação de responsabilidades

Uso de interfaces e polimorfismo

Inversão de dependência (SOLID)

Lógica de negócio aplicada a um cenário realista

🛠️ Tecnologias Utilizadas

Java

Java Time API (LocalDate, DateTimeFormatter)

Programação Orientada a Objetos (POO)

Interface e Polimorfismo

Camada de Services

🧩 Estrutura do Projeto
src/
├── entities/
│   ├── Contract.java
│   └── Installment.java
│
├── services/
│   ├── ContractService.java
│   ├── OnlinePaymentService.java
│   └── PaypalService.java
│
└── Main.java

📦 Modelagem de Domínio
🔹 Contract

Representa um contrato com:

número

data

valor total

lista de parcelas (Installment)

🔹 Installment

Representa uma parcela do contrato, contendo:

data de vencimento

valor da parcela

⚙️ Camada de Serviços
🔹 ContractService

Responsável por:

processar o contrato

calcular parcelas mensais

aplicar juros e taxas

gerar a lista de parcelas com base no número de meses

🔹 OnlinePaymentService (Interface)

Define o contrato para serviços de pagamento online, permitindo diferentes implementações.

🔹 PaypalService

Implementação concreta do serviço de pagamento, aplicando:

1% de juros ao mês

2% de taxa de pagamento

Esse design permite fácil substituição do serviço de pagamento sem alterar a lógica principal do sistema.

▶️ Como Executar o Projeto

Clone o repositório:

git clone git@github.com:SeuUsuario/NomeDoRepositorio.git


Abra o projeto em uma IDE Java (IntelliJ, Eclipse, VS Code)

Execute a classe Main

Informe no console:

número do contrato

data do contrato

valor total

número de parcelas

O sistema exibirá no console todas as parcelas geradas.

📌 Exemplo de Saída
Parcelas:
20/04/2024 - 206.04
20/05/2024 - 208.08
20/06/2024 - 210.12

🧪 Conceitos Aplicados

Encapsulamento

Injeção de dependência via construtor

Polimorfismo

Princípios SOLID (especialmente Inversão de Dependência)

Organização em camadas

Lógica de negócio desacoplada

🚀 Possíveis Melhorias Futuras

Criar novas implementações de OnlinePaymentService

Adicionar testes unitários

Transformar o projeto em uma API REST com Spring Boot

Persistência de dados em banco de dados

Interface gráfica ou interface web

👩‍💻 Autora

Clara Santos Vasconcelos
Desenvolvedora Java Júnior em formação
