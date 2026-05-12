# language: pt

@regressivo
Funcionalidade: Cadastro de entrega de materiais recicláveis
  Como usuário da API
  Quero cadastrar uma nova entrega de materiais recicláveis
  Para que o registro seja salvo corretamente no sistema

  Cenário: Cadastro bem-sucedido de entrega
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor      |
      | numeroEntrega  | 1          |
      | nomeEntregador | Ana Silva  |
      | localEntrega   | Campinas   |
      | dataEntrega    | 2026-05-11 |
    E que a entrega possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | 10         |
      | Vidro        | 5          |
      | Papel        | 2          |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 201

  Cenário: Cadastro de entrega sem sucesso ao informar dados inválidos
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor      |
      | numeroEntrega  | 2          |
      | nomeEntregador |            |
      | localEntrega   | Campinas   |
      | dataEntrega    | 2026-05-11 |

    E que a entrega possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | -5         |
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 400
    E o corpo de resposta da api deve retornar a mensagem:
      """
      Dados fornecidos estão em formato inválido.
      """

  Cenário: Cadastro de entrega sem sucesso ao não informar materiais recicláveis
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor         |
      | numeroEntrega  | 3             |
      | nomeEntregador | Mariana Lima  |
      | localEntrega   | Campinas      |
      | dataEntrega    | 2026-05-11    |
    E que a entrega não possua materiais cadastrados
    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas
    Então o status code da resposta deve ser 400
    E o corpo de resposta da api deve retornar a mensagem:
      """
      A entrega deve possuir ao menos um material reciclável.
      """