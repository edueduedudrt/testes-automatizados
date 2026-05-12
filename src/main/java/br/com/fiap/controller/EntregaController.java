package br.com.fiap.controller;
import br.com.fiap.model.ErrorMessageModel;
import br.com.fiap.model.EntregaModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entregas")
public class EntregaController {

    @PostMapping
    public ResponseEntity<?> cadastrarEntrega(@RequestBody EntregaModel entrega) {

        if (
                entrega == null ||
                        entrega.getNomeEntregador() == null ||
                        entrega.getNomeEntregador().isBlank()
        ) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorMessageModel(
                            "Dados fornecidos estão em formato inválido."
                    ));
        }

        if (
                entrega.getMateriais() == null ||
                        entrega.getMateriais().isEmpty()
        ) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorMessageModel(
                            "A entrega deve possuir ao menos um material reciclável."
                    ));
        }

        boolean quantidadeInvalida =
                entrega.getMateriais()
                        .stream()
                        .anyMatch(m ->
                                m == null ||
                                        m.getQuantidade() == null ||
                                        m.getQuantidade() <= 0
                        );

        if (quantidadeInvalida) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorMessageModel(
                            "Dados fornecidos estão em formato inválido."
                    ));
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(entrega);
    }
}