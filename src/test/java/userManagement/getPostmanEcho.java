package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.JsonReader;
import utils.SoftAssertionUtils;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class getPostmanEcho {

    SoftAssertionUtils softAssertion;

    @BeforeMethod
    public void setup() {
        softAssertion = new SoftAssertionUtils();
    }

    //JSON TEST DATA

    @Test()
    public void validateTestJsonFromJSON() throws IOException
    {
        String username= JsonReader.getTestData("username");
        String password=JsonReader.getTestData("password");

        Response resp= given()
                .auth()
                .digest(username,password)
                .when()
                .get("https://postman-echo.com/digest-auth");

        int actualStatusCode= resp.statusCode();
        assertEquals(actualStatusCode, StatusCode.SUCCESS.code);
        System.out.println(resp.body().asString());
    }


    //DIGEST AUTH
    @Test
    public void validateResponseBodyGetDigestAuth()
    {
        Response resp= given()
                .auth()
                .digest("postman","password")
                .when()
                .get("https://postman-echo.com/digest-auth");

        int actualStatusCode= resp.statusCode();
        assertEquals(actualStatusCode, StatusCode.SUCCESS.code);
        System.out.println(resp.body().asString());
    }

}
