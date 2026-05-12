package steps;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import model.ErrorMessageModel;
import org.junit.Assert;
import services.CadastroEntregaService;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

public class CadastroEntregaSteps {

        CadastroEntregaService cadastroEntregaService =
                new CadastroEntregaService();

        @Dado("que eu tenha os seguintes dados da entrega:")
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

        @E("que a entrega possua os seguintes materiais:")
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

        @E("que a entrega não possua materiais cadastrados")
        public void queAEntregaNaoPossuaMateriaisCadastrados() {

            cadastroEntregaService
                    .getEntregaModel()
                    .getMateriais()
                    .clear();
        }

        @Quando("eu enviar a requisição para o endpoint {string} de cadastro de entregas")
        public void euEnviarARequisicaoParaOEndpointDeCadastroDeEntregas(String endpoint) {

            cadastroEntregaService.cadastrarEntrega(endpoint);
        }

        @Então("o status code da resposta deve ser {int}")
        public void oStatusCodeDaRespostaDeveSer(Integer statusCodeEsperado) {

            Assert.assertEquals(
                    statusCodeEsperado.intValue(),
                    cadastroEntregaService
                            .getResponse()
                            .statusCode()
            );
        }

        @E("o corpo de resposta da api deve retornar a mensagem:")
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
