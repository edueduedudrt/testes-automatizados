package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;

import io.restassured.module.jsv.JsonSchemaValidator;

import model.ErrorMessageModel;
import org.junit.Assert;
import services.CadastroEntregaService;

import java.util.List;
import java.util.Map;

public class ValidarContratoCadastroEntregaSteps {

    CadastroEntregaService cadastroEntregaService =
            new CadastroEntregaService();

    private String contratoEsperado;

    @Dado("que eu tenha os seguintes dados da entrega para validação de contrato:")
    public void queEuTenhaOsSeguintesDadosDaEntrega(DataTable dataTable) {

        List<Map<String, String>> linhas =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> coluna : linhas) {

            cadastroEntregaService.setFieldEntrega(
                    coluna.get("campo"),
                    coluna.get("valor")
            );
        }
    }

    @E("que a entrega para validação possua os seguintes materiais:")
    public void queAEntregaPossuaOsSeguintesMateriais(DataTable dataTable) {

        List<Map<String, String>> materiais =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> material : materiais) {

            cadastroEntregaService.adicionarMaterial(
                    material.get("nomeMaterial"),
                    Integer.parseInt(material.get("quantidade"))
            );
        }
    }

    @Quando("eu enviar a requisição para validação de contrato no endpoint {string}")
    public void euEnviarARequisicaoParaOEndpointDeCadastroDeEntregas(String endpoint) {

        cadastroEntregaService.cadastrarEntrega(endpoint);
    }

    @Então("o status code da validação de contrato deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(Integer statusCodeEsperado) {
        Assert.assertEquals(
                statusCodeEsperado.intValue(),
                cadastroEntregaService
                        .getResponse()
                        .statusCode()
        );
    }

    @E("que o arquivo de contrato esperado é o {string}")
    public void queOArquivoDeContratoEsperadoEO(String nomeContrato) {

        this.contratoEsperado = nomeContrato;
    }

    @Então("a resposta da requisição deve estar em conformidade com o contrato selecionado")
    public void aRespostaDaRequisicaoDeveEstarEmConformidadeComOContratoSelecionado() {
        String caminhoContrato = "";
        switch (contratoEsperado) {
            case "Cadastro bem-sucedido de entrega" ->
                    caminhoContrato =
                            "schemas/cadastro-bem-sucedido-de-entrega.json";
            case "Cadastro com erro de entrega" ->
                    caminhoContrato =
                            "schemas/cadastro-com-erro-de-entrega.json";
            default ->
                    throw new IllegalStateException(
                            "Contrato não encontrado: " + contratoEsperado
                    );
        }
        cadastroEntregaService
                .getResponse()
                .then()
                .assertThat()
                .body(
                        JsonSchemaValidator.matchesJsonSchemaInClasspath(
                                caminhoContrato
                        )
                );
    }

    @E("o corpo de resposta da validação de contrato deve retornar a mensagem:")
    public void oCorpoDeRespostaDaApiDeveRetornarAMensagem(String mensagemEsperada) {
        ErrorMessageModel errorMessage =
                cadastroEntregaService
                        .getResponse()
                        .as(ErrorMessageModel.class);
        Assert.assertEquals(
                mensagemEsperada,
                errorMessage.getMessage()
        );
    }
}