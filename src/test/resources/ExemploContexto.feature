# language: pt

@regressivo
Funcionalidade: Deletar uma entrega de materiais recicláveis
  Como usuário da API
  Quero conseguir deletar uma entrega
  Para que o registro seja removido corretamente do sistema

  Contexto:
    Dado que eu tenha os seguintes dados da entrega:
      | campo          | valor      |
      | numeroEntrega  | 6          |
      | nomeEntregador | Ana Silva  |
      | localEntrega   | Campinas   |
      | dataEntrega    | 2026-05-11 |

    E que a entrega possua os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | 10         |
      | Vidro        | 5          |

    Quando eu enviar a requisição para o endpoint "/entregas" de cadastro de entregas

  Cenário: Deve ser possível deletar uma entrega
    Dado que eu recupere o ID da entrega criada no contexto

    Quando eu enviar a requisição com o ID para o endpoint "/entregas" de deleção de entrega

    Então o status code da resposta deve ser 204

  Cenário: Não deve ser possível deletar uma entrega inexistente
    Dado que eu informe um ID de entrega inexistente

    Quando eu enviar a requisição com o ID para o endpoint "/entregas" de deleção de entrega

    Então o status code da resposta deve ser 404

    E o corpo de resposta da api deve retornar a mensagem:
      """
      Entrega não encontrada.
      """

  Cenário: Deve ser possível consultar uma entrega cadastrada no contexto
    Dado que eu recupere o ID da entrega criada no contexto

    Quando eu enviar a requisição com o ID para o endpoint "/entregas" de consulta de entrega

    Então o status code da resposta deve ser 200

    E a resposta deve conter os dados da entrega cadastrada

    E a resposta deve conter os seguintes materiais:
      | nomeMaterial | quantidade |
      | Plástico     | 10         |
      | Vidro        | 5          |