package stepDefinitions;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.cucumber.java.en.*;

public class OpenLibrarySteps {
    Response response;

    @Given("the OpenLibrary API endpoint")
    public void setBaseUri() {
        baseURI = "https://openlibrary.org";
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = given()
                .relaxedHTTPSValidation() // ✅ Ignore SSL certificate validation
                .when()
                .get(endpoint);
    }

    @Then("the response should contain {string} as {string}")
    public void validatePersonalName(String key, String value) {
        response.then().statusCode(200).body(key, equalTo(value));
    }

    @Then("the response should contain {string} with {string}")
    public void validateAlternateNames(String key, String value) {
        response.then().body(key, hasItem(value));
    }
}