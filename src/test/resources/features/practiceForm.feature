#language: pt
@practiceForm
Funcionalidade: Preenchimento do formulário de prática
  Como usuário do sistema
  Eu quero preencher o formulário de prática
  Para validar o funcionamento completo do formulário

  @web
  Cenário: Preencher formulário com sucesso
    Dado que estou na página do formulário de prática
    Quando preencho o formulário com os seguintes dados:
      | Campo           | Valor                |
      | Nome            | João                 |
      | Sobrenome       | da Silva             |
      | Email           | joao@email.com       |
      | Gênero          | Male                 |
      | Telefone        | 9999999999           |
      | DataNascimento  | 10 de Outubro de 1990|
      | Matéria         | Maths                |
      | Hobbies         | Sports               |
      | Endereço        | Rua dos Testes, 123  |
      | Estado          | NCR                  |
      | Cidade          | Delhi                |
    E faço upload de uma imagem
    E submeto o formulário
    Então o modal de sucesso deve ser exibido
    E devo validar que os dados preenchidos estão corretos na tabela do modal

