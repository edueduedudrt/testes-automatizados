# language: pt

@regressivo
Funcionalidade: Validar o contrato ao realizar um cadastro bem-sucedido de entrega
  Como usuário da API
  Quero cadastrar uma nova entrega bem-sucedido
  Para que eu cosniga validar se o contrato esta conforme o esperado
  Cenario: Validar contrato do cadastro bem-sucedido de entrega
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor        |
      | numeroPedido   | 1            |
      | nomeEntregador | Ana Silva    |
      | statusEntrega  | EM_SEPARACAO |
      | dataEntrega    | 2024-08-22   |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 201
    E que o arquivo de contrato esperado é o "Cadastro bem-sucedido de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado

  Cenario: Validar contrato do cadastro bem-sucedido de entrega com status diferente
    Dado que eu tenha os seguintes dados da entrega:
      | campo            | valor           |
      | numeroPedido     | 2               |
      | nomeEntregador   | Carlos Souza    |
      | statusEntrega    | ENTREGUE        |
      | dataEntrega      | 2024-09-10      |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 201
    E que o arquivo de contrato esperado é o "Cadastro bem-sucedido de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado

  Cenario: Validar contrato do cadastro de entrega com erro de requisição
    Dado que eu tenha os seguintes dados da entrega:
      | campo            | valor           |
      | numeroPedido     |                 |
      | nomeEntregador   |                 |
      | statusEntrega    | INVALIDO        |
      | dataEntrega      | 2024-13-99      |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 400
    E que o arquivo de contrato esperado é o "Cadastro com erro de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado