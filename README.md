# 💳 Gerenciamento de Transações

**API REST para gerenciamento e monitoramento de transações financeiras, desenvolvida com Java e Spring Boot.**

## 📌 Sobre o projeto

O Gerenciamento de Transações é uma API REST desenvolvida para registrar, consultar, excluir e acompanhar transações financeiras.

O projeto simula uma necessidade comum em sistemas financeiros: manter um histórico organizado de movimentações e disponibilizar informações que ajudem no acompanhamento das operações.

Além do gerenciamento das transações, a aplicação possui um recurso de relatório que analisa as movimentações realizadas no último minuto, apresentando indicadores como quantidade de transações, maior valor, menor valor, soma e média.

## 🎯 Problema que o projeto busca resolver

Em aplicações que trabalham com movimentações financeiras, é importante manter os registros organizados e permitir o acompanhamento dos valores movimentados.

Sem uma estrutura adequada, pode ser difícil:

- Consultar o histórico de transações.
- Identificar os valores movimentados.
- Acompanhar o volume de operações recentes.
- Obter indicadores para auxiliar na análise das movimentações.
- Manter os dados organizados e acessíveis por meio de uma API.

A aplicação busca atender a essas necessidades por meio de operações REST e geração de relatórios estatísticos.

## 🌎 Aplicações em cenários reais

A solução pode servir como base para funcionalidades presentes em:

- **Sistemas bancários:** registro e consulta de movimentações financeiras.
- **Plataformas de pagamento:** acompanhamento de operações realizadas.
- **Sistemas de controle financeiro:** organização de entradas e movimentações.
- **Aplicações comerciais:** monitoramento de transações e análise de valores.
- **Dashboards financeiros:** fornecimento de indicadores para visualização de operações recentes.

O projeto possui caráter demonstrativo e pode ser expandido para atender regras de negócio mais complexas.

## ⚙️ Funcionalidades

- Cadastro de novas transações financeiras.
- Listagem das transações registradas.
- Exclusão de transações por identificador.
- Registro automático da data e horário da transação.
- Verificação da existência de uma transação antes da exclusão.
- Tratamento personalizado de erros.
- Geração de relatório das transações realizadas no último minuto.

### 📊 Relatório de transações

O relatório disponibiliza os seguintes indicadores:

| Indicador | Descrição |
|---|---|
| Quantidade | Número de transações realizadas no período. |
| Maior valor | Maior transação registrada. |
| Menor valor | Menor transação registrada. |
| Soma | Valor total das transações. |
| Média | Valor médio das transações. |

Essas informações podem ser utilizadas para alimentar dashboards e auxiliar no monitoramento de movimentações financeiras.

## 🛠️ Tecnologias utilizadas

- **Java 21** — linguagem de programação.
- **Spring Boot** — desenvolvimento da aplicação e disponibilização da API REST.
- **Spring Data JPA** — persistência e acesso aos dados.
- **Hibernate** — mapeamento objeto-relacional.
- **MariaDB/MySQL** — banco de dados relacional.
- **Maven** — gerenciamento de dependências e build.
- **Lombok** — redução de código repetitivo.
- **Bean Validation** — validação de dados.

## 🏗️ Estrutura do projeto

```text
src
├── main
│   ├── java
│   │   └── teste.entrevista
│   │       ├── Controller
│   │       ├── database
│   │       ├── Entity
│   │       ├── Gerenciadordeerros
│   │       ├── Repository
│   │       ├── Service
│   │       └── EntrevistaApplication.java
│   │
│   └── resources
│       └── application.yml
│
└── test
    └── java
```

### Organização em camadas

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints.
- **Service:** concentra as regras de negócio e o processamento das transações.
- **Repository:** realiza as operações de acesso ao banco de dados.
- **Entity:** representa as entidades persistidas.
- **Database:** contém os objetos utilizados na comunicação de dados, como DTOs.
- **Gerenciador de erros:** centraliza o tratamento de exceções da aplicação.

## 🚀 Como executar o projeto

### Pré-requisitos

- Java 21 ou superior.
- Maven.
- MariaDB ou MySQL.
- IDE de sua preferência, como IntelliJ IDEA.

### 1. Clone o repositório

```bash
git clone https://github.com/gabrielbindasdev/gerenciamento-transacoes.git
```

### 2. Acesse o projeto

```bash
cd gerenciamento-transacoes
```

### 3. Configure o banco de dados

Configure a conexão com seu banco de dados no arquivo `src/main/resources/application.yml`.

Utilize suas próprias credenciais e mantenha informações sensíveis fora do repositório.

### 4. Execute a aplicação

No Windows:

```bash
mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação será iniciada na porta 8080, conforme a configuração atual do projeto.

## 📚 Conhecimentos aplicados

Durante o desenvolvimento foram trabalhados conceitos importantes do desenvolvimento backend:

- Construção de APIs REST.
- Arquitetura em camadas.
- Separação de responsabilidades.
- Programação orientada a objetos.
- Persistência de dados com JPA.
- Consultas utilizando Spring Data JPA.
- Manipulação de datas e horários com `OffsetDateTime`.
- Operações matemáticas com `BigDecimal`.
- Tratamento personalizado de exceções.
- Organização de DTOs.
- Integração com banco de dados relacional.

## 📌 Próximas Tasks

- Implementar filtros de transações por período.
- Adicionar paginação na listagem de transações..
- Criar um dashboard para visualização dos indicadores financeiros.
- Ampliar a cobertura de testes automatizados.
- Implementar documentação interativa com Swagger/OpenAPI.

## 👨‍💻 Autor

**Gabriel Bindas**

Desenvolvedor em formação, com foco em desenvolvimento backend utilizando Java e Spring Boot, interessado na construção de APIs REST, integração com bancos de dados e desenvolvimento de soluções para problemas reais.

🔗 [GitHub](https://github.com/gabrielbindasdev)

---

⭐ Se este projeto foi útil ou interessante, considere deixar uma estrela no repositório!
