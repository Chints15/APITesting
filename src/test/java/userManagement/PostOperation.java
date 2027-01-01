package userManagement;

import core.StatusCode;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;


public class PostOperation {

    @Test
    public void validatePostInputAsString()
    {
        RestAssured.baseURI="https://reqres.in/api";

        Response resp=
                given()
                        .header("Content-Type","application/json")
                        .body("{\"name\":\"hello\",\"job\":\"test\"}")
                        .when()
                        .post("/users");

        assertEquals(resp.getStatusCode(), StatusCode.CREATED.code);
        System.out.println(resp.getBody().asString());
    }

//PUT OPERATION
    @Test
    public void validatePutInputAsString()
    {
        RestAssured.baseURI="https://reqres.in/api";
        Response resp=
                given()
                        .header("Content-Type","application/json")
                        .body("{\"name\":\"good\",\"job\":\"test\"}")
                        .when()
                        .put("/users/422");

        assertEquals(resp.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(resp.getBody().asString());
    }

    //PATCH OPERATION
    @Test
    public void validatePatchInputAsString()
    {
        RestAssured.baseURI="https://reqres.in/api";
        Response resp=
                given()
                        .header("Content-Type","application/json")
                        .body("{\"job\":\"OK\"}")
                        .when()
                        .patch("/users/422");

        assertEquals(resp.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(resp.getBody().asString());
    }
}
