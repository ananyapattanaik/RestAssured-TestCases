package com.casestudy;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.json.JSONObject;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BDDRestAssuredCaseStudy {
	@BeforeClass
    public void setUp() {
        // Base URI setup
        RestAssured.baseURI = "https://reqbin.com/echo/post/json";
    }
	
	@Test
    public void PostRequestBDD() {

        // Create JSON Body
        System.out.println("BDD Approach is started");

        JSONObject requestBody = new JSONObject();
        requestBody.put("title", "Test PostRequest BDD");
        requestBody.put("body", "Test Postbody");
        requestBody.put("userId", 6);

        System.out.println("Request Body: " + requestBody.toString());

        // BDD Style API Testing
        given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())

        .when()
                .post("/posts")

        .then()
                .log().all()
                .statusCode(201)
                .statusLine(containsString("201"))
                .contentType("application/json")
                .body("title", equalTo("Test PostRequest BDD"))
                .body("body", equalTo("Test Postbody"))
                .body("userId", equalTo(6))
                .body("id", notNullValue())
                .time(lessThan(5000L));

        System.out.println("BDD Approach is completed");
    }
}

