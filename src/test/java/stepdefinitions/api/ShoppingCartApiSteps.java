package stepdefinitions.api;

import api.RestClient;
import api.APIResources;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.ConfigReader;
import utils.LoggerUtils;

public class ShoppingCartApiSteps {

    Response response;
    static int cartId;
    static String token;

    String baseUrl = ConfigReader.get("apiBaseUrl");

    @Given("user logs in via api")
    public void user_logs_in_via_api() {

        String payload = "{ \"username\":\"mor_2314\", \"password\":\"83r5^_\" }";

        response = RestClient.post(baseUrl + APIResources.LOGIN_API.getResource(), null, payload);
        response.then().statusCode(201);

        token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token was not generated");
        LoggerUtils.info("Token Generated Successfully");
    }

    @Then("token should be generated")
    public void token_should_be_generated() {
        Assert.assertNotNull(token);
    }

    @When("user gets all products via api")
    public void user_gets_all_products() {
        response = RestClient.get(baseUrl + ConfigReader.get("getProductsEndpoint"), null);
        response.then().statusCode(200);
    }

    @Then("products should be returned")
    public void products_should_be_returned() {
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0);
    }

    @When("user gets single product via api")
    public void user_gets_single_product() {
        response = RestClient.get(baseUrl + ConfigReader.get("getSingleProductEndpoint"), null);
        response.then().statusCode(200);
    }

    @Then("product details should be returned")
    public void product_details_should_be_returned() {
        Assert.assertNotNull(response.jsonPath().get("title"));
    }

    @When("user adds product to cart via api")
    public void user_adds_product_to_cart_via_api() {

        String payload = "{ \"userId\":1, \"date\":\"2025-01-01\","
                + "\"products\":[{\"productId\":1,\"quantity\":2}] }";

        response = RestClient.post(baseUrl + ConfigReader.get("cartEndpoint"), null, payload);
        response.then().statusCode(201);

        cartId = response.jsonPath().getInt("id");
        LoggerUtils.info("Cart created with ID : " + cartId);
    }

    @Then("cart should be created")
    public void cart_should_be_created() {
        Assert.assertTrue(cartId > 0);
    }

    @When("user updates cart quantity via api")
    public void user_updates_cart_quantity() {

        String payload = "{ \"userId\":1, \"date\":\"2025-01-01\","
                + "\"products\":[{\"productId\":1,\"quantity\":5}] }";

        response = RestClient.put(baseUrl + ConfigReader.get("updateCartEndpoint") + "/" + cartId, null, payload);
        response.then().statusCode(200);
    }

    @Then("cart should be updated")
    public void cart_should_be_updated() {
        Assert.assertEquals(response.jsonPath().getInt("id"), cartId);
    }

    @When("user removes product from cart via api")
    public void user_removes_product() {
        response = RestClient.delete(baseUrl + ConfigReader.get("deleteCartEndpoint") + "/" + cartId, null);
        response.then().statusCode(200);
    }

    @Then("cart should be deleted")
    public void cart_should_be_deleted() {
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
