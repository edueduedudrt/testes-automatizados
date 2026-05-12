# language: pt

@regressivo
Funcionalidade: Validar contrato do cadastro de entrega de materiais recicláveis

  Cenário: Validar contrato do cadastro bem-sucedido de entrega

    Dado que eu tenha os seguintes dados da entrega para validação de contrato:
      | campo          | valor      |
      | numeroEntrega  | 4          |
      | nomeEntregador | Ana Silva  |
      | localEntrega   | Campinas   |
      | dataEntrega    | 2026-05-11 |
    E que a entrega para validação possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | 10         |
      | Vidro        | 5          |
    Quando eu enviar a requisição para validação de contrato no endpoint "/entregas"
    Então o status code da validação de contrato deve ser 201
    E que o arquivo de contrato esperado é o "Cadastro bem-sucedido de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado


  Cenário: Validar contrato do cadastro de entrega com múltiplos materiais

    Dado que eu tenha os seguintes dados da entrega para validação de contrato:
      | campo          | valor         |
      | numeroEntrega  | 5             |
      | nomeEntregador | Carlos Souza  |
      | localEntrega   | São Paulo     |
      | dataEntrega    | 2026-05-11    |
    E que a entrega para validação possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Papel        | 15         |
      | Alumínio     | 8          |
      | Vidro        | 3          |
    Quando eu enviar a requisição para validação de contrato no endpoint "/entregas"
    Então o status code da validação de contrato deve ser 201
    E que o arquivo de contrato esperado é o "Cadastro bem-sucedido de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado


  Cenário: Validar contrato do cadastro de entrega com erro de requisição

    Dado que eu tenha os seguintes dados da entrega para validação de contrato:
      | campo          | valor      |
      | numeroEntrega  |            |
      | nomeEntregador |            |
      | localEntrega   |            |
      | dataEntrega    | 2026-13-99 |
    E que a entrega para validação possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | -5         |
    Quando eu enviar a requisição para validação de contrato no endpoint "/entregas"
    Então o status code da validação de contrato deve ser 400
    E que o arquivo de contrato esperado é o "Cadastro com erro de entrega"
    Então a resposta da requisição deve estar em conformidade com o contrato selecionado