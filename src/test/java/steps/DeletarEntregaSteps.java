package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;

import model.EntregaModel;
import model.ErrorMessageModel;
import model.MaterialEntregaModel;

import org.junit.Assert;
import java.util.List;
import java.util.Map;

public class DeletarEntregaSteps {

    services.CadastroEntregaService cadastroEntregaService =
            new services.CadastroEntregaService();

    private Integer idEntrega;

    @Dado("que eu tenha os seguintes dados da entrega para deleção:")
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

    @E("que a entrega para deleção possua os seguintes materiais:")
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

    @Quando("eu enviar a requisição de criação da entrega para o endpoint {string}")
    public void euEnviarARequisicaoParaOEndpointDeCadastroDeEntregas(String endpoint) {

        cadastroEntregaService.cadastrarEntrega(endpoint);

        EntregaModel entrega =
                cadastroEntregaService
                        .getResponse()
                        .as(EntregaModel.class);

        idEntrega = entrega.getNumeroEntrega();
    }

    @Dado("que eu recupere o ID da entrega criada no contexto")
    public void queEuRecupereOIDDaEntregaCriadaNoContexto() {

        Assert.assertNotNull(idEntrega);
    }

    @Dado("que eu informe um ID de entrega inexistente")
    public void queEuInformeUmIDDeEntregaInexistente() {

        idEntrega = 999999;
    }

    @Quando("eu enviar a requisição com o ID para o endpoint {string} de deleção de entrega")
    public void euEnviarARequisicaoComOIDParaOEndpointDeDelecaoDeEntrega(String endpoint) {

        cadastroEntregaService.deletarEntrega(
                endpoint,
                idEntrega
        );
    }

    @Quando("eu enviar a requisição com o ID para o endpoint {string} de consulta de entrega")
    public void euEnviarARequisicaoComOIDParaOEndpointDeConsultaDeEntrega(String endpoint) {

        cadastroEntregaService.consultarEntrega(
                endpoint,
                idEntrega
        );
    }

    @Então("o status code da operação deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(Integer statusCodeEsperado) {

        Assert.assertEquals(
                statusCodeEsperado.intValue(),
                cadastroEntregaService
                        .getResponse()
                        .statusCode()
        );
    }

    @E("o corpo de resposta da deleção deve retornar a mensagem:")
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

    @E("a resposta deve conter os dados da entrega cadastrada")
    public void aRespostaDeveConterOsDadosDaEntregaCadastrada() {

        EntregaModel entrega =
                cadastroEntregaService
                        .getResponse()
                        .as(EntregaModel.class);

        Assert.assertEquals(
                "Ana Silva",
                entrega.getNomeEntregador()
        );

        Assert.assertEquals(
                "Campinas",
                entrega.getLocalEntrega()
        );

        Assert.assertEquals(
                "2024-08-22",
                entrega.getDataEntrega()
        );
    }

    @E("a resposta deve conter os seguintes materiais:")
    public void aRespostaDeveConterOsSeguintesMateriais(DataTable dataTable) {

        EntregaModel entrega =
                cadastroEntregaService
                        .getResponse()
                        .as(EntregaModel.class);

        List<MaterialEntregaModel> materiaisRetornados =
                entrega.getMateriais();

        List<Map<String, String>> materiaisEsperados =
                dataTable.asMaps(String.class, String.class);

        Assert.assertEquals(
                materiaisEsperados.size(),
                materiaisRetornados.size()
        );

        for (int i = 0; i < materiaisEsperados.size(); i++) {

            Map<String, String> esperado =
                    materiaisEsperados.get(i);

            MaterialEntregaModel retornado =
                    materiaisRetornados.get(i);

            Assert.assertEquals(
                    esperado.get("nomeMaterial"),
                    retornado.getNomeMaterial()
            );

            Assert.assertEquals(
                    Integer.valueOf(
                            esperado.get("quantidade")
                    ),
                    retornado.getQuantidade()
            );
        }
    }
}