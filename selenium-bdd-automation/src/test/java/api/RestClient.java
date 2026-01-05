package api;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestClient {

    private static RequestSpecification baseRequest(String token) {

        RequestSpecification req = given()
                .contentType(ContentType.JSON)
                .log().all();

        if (token != null && !token.isEmpty()) {
            req.header("Authorization", "Bearer " + token);
        }

        return req;
    }

    public static Response get(String url, String token) {
        return baseRequest(token).get(url);
    }

    public static Response post(String url, String token, Object body) {
        return baseRequest(token).body(body).post(url);
    }

    public static Response put(String url, String token, Object body) {
        return baseRequest(token).body(body).put(url);
    }

    public static Response delete(String url, String token) {
        return baseRequest(token).delete(url);
    }
}
