package com.saucedemo.tests;

import com.saucedemo.utilities.ApiUtils;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ApiTest {
    private static final Logger logger = LogManager.getLogger(ApiTest.class);

    @Test(priority = 1, description = "Validate GET API Response status code and fields")
    public void validateGetEndpoint() {
        logger.info("Executing GET API Test.");
        Response response = ApiUtils.get("/posts/1", null);
        
        Assert.assertEquals(response.getStatusCode(), 200, "GET status code mismatch!");
        Assert.assertEquals(response.jsonPath().getInt("id"), 1, "GET ID field mismatch!");
        Assert.assertNotNull(response.jsonPath().getString("title"), "GET Title is null!");
        logger.info("GET API successfully validated. Status: 200");
    }

    @Test(priority = 2, description = "Validate POST API creating a resources")
    public void validatePostEndpoint() {
        logger.info("Executing POST API Test.");
        
        Map<String, Object> body = new HashMap<>();
        body.put("title", "Enterprise Framework");
        body.put("body", "Java 21, Selenium 4, Cucumber, TestNG BDD");
        body.put("userId", 101);

        Response response = ApiUtils.post("/posts", body, null);

        Assert.assertEquals(response.getStatusCode(), 201, "POST status code mismatch!");
        Assert.assertEquals(response.jsonPath().getString("title"), "Enterprise Framework", "POST title mismatch!");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 101, "POST userId mismatch!");
        logger.info("POST API successfully validated. Status: 201");
    }

    @Test(priority = 3, description = "Validate PUT API updating resources")
    public void validatePutEndpoint() {
        logger.info("Executing PUT API Test.");

        Map<String, Object> body = new HashMap<>();
        body.put("id", 1);
        body.put("title", "Updated Enterprise Title");
        body.put("body", "Modified body content");
        body.put("userId", 1);

        Response response = ApiUtils.put("/posts/1", body, null);

        Assert.assertEquals(response.getStatusCode(), 200, "PUT status code mismatch!");
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated Enterprise Title", "PUT title mismatch!");
        logger.info("PUT API successfully validated. Status: 200");
    }

    @Test(priority = 4, description = "Validate DELETE API removing resources")
    public void validateDeleteEndpoint() {
        logger.info("Executing DELETE API Test.");
        Response response = ApiUtils.delete("/posts/1", null);

        Assert.assertEquals(response.getStatusCode(), 200, "DELETE status code mismatch!");
        logger.info("DELETE API successfully validated. Status: 200");
    }
}
