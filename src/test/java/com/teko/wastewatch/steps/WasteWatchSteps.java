package com.teko.wastewatch.steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.instanceOf;

public class WasteWatchSteps {

    private static final String BASE_URL = setting("WASTEWATCH_BASE_URL", "http://localhost:8080");
    private static final String ADMIN_USER = "admin";

    private Response response;

    private static String setting(String name, String fallback) {
        String value = System.getProperty(name, System.getenv(name));
        return value == null || value.isBlank() ? fallback : value;
    }

    private static String adminPassword() {
        String password = setting("WASTE_ADMIN_PASSWORD", null);
        if (password == null) {
            throw new IllegalStateException("Defina WASTE_ADMIN_PASSWORD com a mesma senha usada pela API.");
        }
        return password;
    }

    @Dado("que a API está online e configurada com Basic Auth")
    public void apiOnlineComAuth() {
        RestAssured.baseURI = BASE_URL;
    }

    @Dado("que eu não informe as credenciais de acesso")
    public void semCredenciais() {
        RestAssured.baseURI = BASE_URL;
    }

    @Dado("que a API retorna dados de monitoramento")
    public void apiDadosMonitoramento() {
        RestAssured.baseURI = BASE_URL;
    }

    @Quando("eu fizer uma requisição GET para {string}")
    public void getAutenticado(String endpoint) {
        response = given().auth().preemptive().basic(ADMIN_USER, adminPassword()).when().get(endpoint);
    }

    @Quando("eu consultar os alertas no endpoint {string}")
    public void consultaParaContrato(String endpoint) {
        getAutenticado(endpoint);
    }

    @Quando("eu tentar acessar o endpoint {string}")
    public void getSemAuth(String endpoint) {
        response = given().when().get(endpoint);
    }

    @Então("o status code deve ser {int}")
    public void validarStatusCode(Integer code) {
        response.then().statusCode(code);
    }

    @Então("a resposta deve conter uma lista de alertas")
    public void validarLista() {
        response.then().body("$", instanceOf(List.class));
    }

    @Então("o corpo da resposta deve validar contra o schema {string}")
    public void validarContrato(String schemaPath) {
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/" + schemaPath));
    }
}
