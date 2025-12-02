# Teste Pratico

Projeto criado para atender aos requisitos do desafio prático (Análise Crítica + Teste Web + Teste API) usando Java, JUnit, Cucumber, Selenium e RestAssured no padrão Page Object (Features, Steps, Pages e Maps).

Escopo coberto:
- **Parte 1:** análise crítica dos requisitos de cancelamento.
- **Parte 2:** automação Web (E2E) do formulário https://demoqa.com/automation-practice-form.
- **Parte 3:** automação de API para o serviço Books em https://fakerestapi.azurewebsites.net/api/v1.

## 📋 Estrutura do Projeto

O projeto está organizado em três partes principais conforme os requisitos:

### PARTE 1 – Análise Crítica de Requisitos
Documento de análise de ambiguidades e lacunas em especificações de requisitos, localizado em:
- `src/test/resources/analise_critica_requisitos.md`

### PARTE 2 – Teste Automatizado (Front-End)
Testes E2E automatizados com Cucumber para o formulário de prática em:
- **URL:** https://demoqa.com/automation-practice-form
- **Feature:** `src/test/resources/features/practiceForm.feature`
- **Steps:** `src/test/java/br/com/testePratico/steps/PracticeFormSteps.java`
- **Map:** `src/test/java/br/com/testePratico/maps/PracticeFormMap.java`
- **Page:** `src/test/java/br/com/testePratico/pages/PracticeFormPage.java`

### PARTE 3 – Teste Automatizado (Back-End)
Testes de API REST com Cucumber para o serviço de Books:
- **URL Base:** https://fakerestapi.azurewebsites.net/api/v1
- **Feature:** `src/test/resources/features/booksApi.feature`
- **Steps:** `src/test/java/br/com/testePratico/steps/BooksApiSteps.java`
- **Model:** `src/test/java/br/com/testePratico/api/Book.java`

## 🛠️ Tecnologias Utilizadas

- **Java 11**
- **Maven** - Gerenciamento de dependências
- **JUnit 4** - Framework de testes
- **Cucumber 7.3.3** - BDD Framework
- **Selenium WebDriver 4.1.3** - Automação web
- **WebDriverManager 5.1.0** - Gerenciamento automático de drivers
- **RestAssured 5.3.0** - Testes de API REST
- **Jackson 2.15.2** - Serialização/Deserialização JSON

## 📦 Dependências

Todas as dependências estão configuradas no arquivo `pom.xml`.

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior
- Maven 3.6 ou superior
- Navegador Chrome instalado (para testes E2E)

### Executar todos os testes
```bash
mvn test
```

### Executar apenas testes do formulário (Front-End)
Altere a tag no `RunnerTest.java` para `tags = "@web"` ou `tags = "@practiceForm"` e execute:
```bash
mvn test -Dtest=RunnerTest
```

### Executar apenas testes de API (Back-End)
Altere a tag no `RunnerTest.java` para `tags = "@api"` ou `tags = "@booksApi"` e execute:
```bash
mvn test -Dtest=RunnerTest
```

### Executar testes específicos por tag
As features possuem as seguintes tags:
- **Web:** `@practiceForm` ou `@web` - Testes do formulário (1 cenário)
- **API:** `@booksApi` ou `@api` - Todos os testes de API (5 cenários)
- **API específicos:** `@criar`, `@recuperar`, `@alterar`, `@deletar`, `@validacao`

Para executar testes específicos, altere a propriedade `tags` no `RunnerTest.java`:
- `tags = "@web"` - Apenas testes web
- `tags = "@api"` - Apenas testes de API
- `tags = "@api and @criar"` - Apenas teste de criar Book
- `tags = "@api and @recuperar"` - Apenas teste de recuperar Book

### Executar em modo headless
```bash
mvn test -Dheadless=true
```

## 📝 Testes Implementados

### PARTE 2 - Teste E2E do Formulário

O teste `practiceForm.feature` valida:
- ✅ Preenchimento completo do formulário com todos os campos
- ✅ Seleção de gênero (Male)
- ✅ Seleção de data de nascimento (Date Picker React)
- ✅ Preenchimento de matéria favorita (Autocomplete)
- ✅ Seleção de hobbies (Sports)
- ✅ Upload de arquivo de imagem
- ✅ Seleção de Estado e Cidade (Combo Box React)
- ✅ Validação do modal de sucesso
- ✅ Validação de todos os campos preenchidos na tabela do modal

**Dados de teste utilizados:**
- Nome: João da Silva
- Email: joao@email.com
- Gênero: Male
- Telefone: 9999999999
- Data de nascimento: 10 de Outubro de 1990
- Matéria: Maths
- Hobbies: Sports
- Endereço: Rua dos Testes, 123
- Estado: NCR | Cidade: Delhi

### PARTE 3 - Testes de API REST

A feature `booksApi.feature` contém os seguintes cenários:

1. **Criar um novo Book com sucesso** - Cria um novo Book via POST e valida os dados retornados
2. **Recuperar um Book por ID** - Recupera um Book via GET e valida os dados
3. **Alterar o título de um Book** - Atualiza o título de um Book via PUT mantendo demais dados
4. **Tentar deletar um Book inexistente** - Tenta deletar um ID inexistente e valida retorno de erro
5. **Tentar criar Book com PageCount inválido** - Valida se há validação server-side para PageCount negativo

**Dados de teste:**
- Title: "Test Automation Advanced"
- Description: "Book created via automated test"
- PageCount: 450
- PublishDate: Data atual no formato ISO

## 📁 Estrutura de Diretórios

```
src/
├── main/
│   └── java/
│       └── br/com/testePratico/
└── test/
    ├── java/
    │   └── br/com/testePratico/
    │       ├── api/
    │       │   └── Book.java
    │       ├── core/
    │       │   └── Driver.java
    │       ├── enums/
    │       │   └── Browser.java
    │       ├── maps/
    │       │   └── PracticeFormMap.java
    │       ├── pages/
    │       │   └── PracticeFormPage.java
    │       ├── runner/
    │       │   └── RunnerTest.java
    │       └── steps/
    │           ├── BooksApiSteps.java
    │           └── PracticeFormSteps.java
    └── resources/
        ├── analise_critica_requisitos.md
        ├── evidencias/
        ├── features/
        │   ├── booksApi.feature
        │   └── practiceForm.feature
        └── test-image.jpg
```

## 🔧 Configuração

### Navegadores Suportados
O projeto suporta os seguintes navegadores (configurável via enum `Browser`):
- Chrome (padrão)
- Firefox
- Edge
- Internet Explorer

### WebDriverManager
O WebDriverManager gerencia automaticamente o download e configuração dos drivers dos navegadores.

### Padrão Page Object Model
O projeto segue o padrão Page Object Model com:
- **Maps:** Mapeamento de elementos Web (WebElements)
- **Pages:** Classes Page Object com métodos de interação
- **Steps:** Step Definitions do Cucumber
- **Features:** Arquivos Gherkin com cenários de teste

## 📊 Relatórios

Os relatórios de teste são gerados em:
- `target/surefire-reports/` - Relatórios JUnit
- `target/reports/` - Relatórios Cucumber HTML

## 🐛 Troubleshooting

### Erro ao executar testes E2E
- Verifique se o Chrome está instalado
- Certifique-se de que não há outras instâncias do ChromeDriver em execução
- Verifique a conexão com a internet (os testes acessam sites externos)

### Erro ao executar testes de API
- Verifique a conexão com a internet
- Confirme que a API está disponível: https://fakerestapi.azurewebsites.net

### Problemas com upload de arquivo
- Certifique-se de que o arquivo `src/test/resources/test-image.jpg` existe
- Você pode substituir por qualquer imagem .jpg válida

