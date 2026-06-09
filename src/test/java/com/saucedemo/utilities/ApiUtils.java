package com.saucedemo.utilities;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class ApiUtils {
    private static final Logger logger = LogManager.getLogger(ApiUtils.class);

    static {
        // Set default base URI (could be overridden or parameterized in real projects)
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        logger.info("RestAssured default base URI configured to jsonplaceholder.typicode.com");
    }

    private static RequestSpecification getRequestSpec(Map<String, String> headers) {
        RequestSpecification spec = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
        if (headers != null && !headers.isEmpty()) {
            spec.headers(headers);
        }
        return spec;
    }

    /**
     * Executes GET request and returns Response
     */
    public static Response get(String endpoint, Map<String, String> headers) {
        logger.info("Sending GET request to endpoint: " + endpoint);
        Response response = getRequestSpec(headers).get(endpoint);
        logger.info("GET response status: " + response.getStatusCode());
        return response;
    }

    /**
     * Executes POST request and returns Response
     */
    public static Response post(String endpoint, Object body, Map<String, String> headers) {
        logger.info("Sending POST request to endpoint: " + endpoint);
        Response response = getRequestSpec(headers)
                .body(body)
                .post(endpoint);
        logger.info("POST response status: " + response.getStatusCode());
        return response;
    }

    /**
     * Executes PUT request and returns Response
     */
    public static Response put(String endpoint, Object body, Map<String, String> headers) {
        logger.info("Sending PUT request to endpoint: " + endpoint);
        Response response = getRequestSpec(headers)
                .body(body)
                .put(endpoint);
        logger.info("PUT response status: " + response.getStatusCode());
        return response;
    }

    /**
     * Executes DELETE request and returns Response
     */
    public static Response delete(String endpoint, Map<String, String> headers) {
        logger.info("Sending DELETE request to endpoint: " + endpoint);
        Response response = getRequestSpec(headers).delete(endpoint);
        logger.info("DELETE response status: " + response.getStatusCode());
        return response;
    }
}
