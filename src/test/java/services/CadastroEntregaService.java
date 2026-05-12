package services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import br.com.fiap.model.EntregaModel;
import br.com.fiap.model.MaterialEntregaModel;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Set;

public class CadastroEntregaService {

    final EntregaModel entregaModel = new EntregaModel();
    public final Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .create();
    public Response response;
    String baseUrl = "http://localhost:8080";
    String numeroEntrega;

    public void setFieldEntrega(String field, String value) {
        switch (field) {
            case "numeroEntrega" -> {
                if (value != null && !value.isEmpty()) {
                    entregaModel.setNumeroEntrega(Integer.parseInt(value));
                }
            }
            case "nomeEntregador" -> entregaModel.setNomeEntregador(value);
            case "localEntrega" -> entregaModel.setLocalEntrega(value);
            case "dataEntrega" -> entregaModel.setDataEntrega(value);
            default -> throw new IllegalStateException("Unexpected field: " + field);
        }
    }

    public void adicionarMaterial(String nomeMaterial, Integer quantidade) {

        MaterialEntregaModel material = new MaterialEntregaModel();

        material.setNomeMaterial(nomeMaterial);
        material.setQuantidade(quantidade);

        entregaModel.getMateriais().add(material);
    }

    public void cadastrarEntrega(String endpoint) {

        String url = baseUrl + endpoint;

        String body = gson.toJson(entregaModel);

        response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(body)
                        .when()
                        .post(url)
                        .then()
                        .extract()
                        .response();
    }

    public Response getResponse() {
        return response;
    }

    public EntregaModel getEntregaModel() {
        return entregaModel;
    }

    public void retrieveNumeroEntrega() {
        numeroEntrega = String.valueOf(gson.fromJson(response.jsonPath().prettify(), EntregaModel.class).getNumeroEntrega());
    }

    public void deletarEntrega(String endpoint, Integer idEntrega) {

        String url = String.format(
                "%s%s/%s",
                baseUrl,
                endpoint,
                idEntrega
        );

        response =
                given()
                        .accept(ContentType.JSON)
                        .when()
                        .delete(url)
                        .then()
                        .extract()
                        .response();
    }

    public void consultarEntrega(String endpoint, Integer idEntrega) {

        String url = String.format(
                "%s%s/%s",
                baseUrl,
                endpoint,
                idEntrega
        );

        response =
                given()
                        .accept(ContentType.JSON)
                        .when()
                        .get(url)
                        .then()
                        .extract()
                        .response();
    }

    String schemasPath = "src/test/resources/schemas/";
    JSONObject jsonSchema;
    private final ObjectMapper mapper = new ObjectMapper();

    private JSONObject loadJsonFromFile(String filePath) throws IOException {
        try (InputStream inputStream = Files.newInputStream(Paths.get(filePath))) {
            JSONTokener tokener = new JSONTokener(inputStream);
            return new JSONObject(tokener);
        }
    }
    public void setContract(String contract) throws IOException {
        switch (contract) {
        case "Cadastro bem-sucedido de entrega" -> jsonSchema = loadJsonFromFile(schemasPath + "cadastro-bem-sucedido-de-entrega.json");
        case "Cadastro com erro de entrega" -> jsonSchema = loadJsonFromFile(schemasPath + "cadastro-com-erro-de-entrega.json");
            default -> throw new IllegalStateException("Unexpected contract" + contract);
        }
    }

    public Set<ValidationMessage> validateResponseAgainstSchema() throws IOException
    {
        JSONObject jsonResponse = new JSONObject(response.getBody().asString());
        JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V4);
        JsonSchema schema = schemaFactory.getSchema(jsonSchema.toString());
        JsonNode jsonResponseNode = mapper.readTree(jsonResponse.toString());
        Set<ValidationMessage> schemaValidationErrors = schema.validate(jsonResponseNode);
        return schemaValidationErrors;
    }

}
