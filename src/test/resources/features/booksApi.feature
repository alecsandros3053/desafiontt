#language: pt
@booksApi
Funcionalidade: API REST de Books
  Como desenvolvedor
  Eu quero testar a API REST de Books
  Para validar o funcionamento completo do serviço

  @api @criar
  Cenário: Criar um novo Book com sucesso
    Dado que estou usando a API de Books
    Quando crio um novo Book com os seguintes dados:
      | Campo        | Valor                              |
      | Title        | Test Automation Advanced          |
      | Description  | Book created via automated test    |
      | PageCount    | 450                                |
      | PublishDate  | data atual no formato ISO          |
    Então o Book deve ser criado com sucesso
    E os dados retornados devem corresponder aos dados enviados

  @api @recuperar
  Cenário: Recuperar um Book por ID
    Dado que criei um Book na API
    Quando recupero o Book pelo ID
    Então os dados do Book devem ser retornados corretamente
    E o ID retornado deve ser válido

  @api @alterar
  Cenário: Alterar o título de um Book
    Dado que criei um Book na API
    Quando altero o título do Book mantendo os demais dados
    Então o Book deve ser atualizado com sucesso
    E apenas o título deve ser alterado

  @api @deletar
  Cenário: Tentar deletar um Book inexistente
    Dado que estou usando a API de Books
    Quando tento deletar um Book com ID inexistente
    Então deve retornar um erro apropriado

  @api @validacao
  Cenário: Tentar criar Book com PageCount inválido
    Dado que estou usando a API de Books
    Quando tento criar um Book com PageCount negativo
    Então deve validar se há validação server-side

