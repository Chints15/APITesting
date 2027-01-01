package userManagement;

import core.StatusCode;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

//import jdk.internal.org.jline.terminal.TerminalBuilder;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import  org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.JsonReader;
import utils.PropertyReader;
import utils.SoftAssertionUtils;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static utils.JsonReader.getTestData;

public class getUsers {

    SoftAssertionUtils softAssertion;

    @BeforeMethod
    public void setup() {
         softAssertion = new SoftAssertionUtils();
    }

    @Test
    public void getUserData() {
        given().
                when().
                get("https://reqres.in/api/users?page=2").
                then().
                assertThat().statusCode(200);
    }


    @Test
    public void testGetUsersWithQueryParam() {
        baseURI = "https://reqres.in/api";

        Response resp = given()
                .queryParam("page", 2).
                when().
                get("/users").
                then().
                statusCode(200)
                .extract().response();

        // Asset that the first user in the list has correct values
        resp.then().body("data[0].id", is(7));
        resp.then().body("data[0].first_name", is("Michael"));
        resp.then().body("data[0].last_name", is("Lawson"));
        resp.then().body("data[0].avatar", is("https://reqres.in/img/faces/7-image.jpg"));
    }


    @Test
    public void validateStatusCodeGetUser() {
        baseURI = "https://reqres.in/api/users";

        Response resp = given().queryParam("page", 2).
                        when().get();

        System.out.println(resp.body().asString());
    int actualStatus= resp.statusCode();
    assertEquals(actualStatus,200);
    }


    @Test
    public void validateHeader()
    {
        given().header("Content-Type","application/json")
                .when().get("https://reqres.in/api/users?page=2")
                .then().extract().statusCode();
    }

    // TO PRINT ALL RESPOPNSE HEADERS
    @Test
    public void testFetchHeaders()
    {
      Response resp=  given()
                .when().get("https://reqres.in/api/users?page=2")
                .then().extract().response();

        Headers headers= resp.getHeaders();
        for(Header h: headers)
        {
            System.out.println(h.getName()+" : "+h.getValue());
        }
    }

    @Test(description="valiate 204 for Delete user", groups={"Regression","B_Users"})
    public void verifyStatusCodeDelete()
    {
        Response resp= given().
                        delete("https://reqres.in/api/users/2");
    //using enum for status code
        assertEquals(resp.getStatusCode(), StatusCode.NO_CONTENT.code);
        System.out.println("==============Verified Delete===================");
    }


    // PROPERTIES FILE
    @Test(groups = {"regression"})
    public void validateEnvDataViaProperties() throws IOException {
        String baseURI = PropertyReader.propertyReader("config.properties","serverUrl");

        Response resp = given()
                .queryParam("page", 2).
                when().get(baseURI);

        System.out.println(resp.body().asString());
        int actualStatus= resp.statusCode();
        assertEquals(actualStatus,200);
    }

    //TEST DATA WITH JSON & PROPERTIES FILE
    @Test
    public void validateFromProperties_TestData() throws IOException {
        String baseURI = PropertyReader.propertyReader("config.properties","serverUrl");
        String endpoint=JsonReader.getTestData("endpoint");
        System.out.println("Server URL is:"+ baseURI+endpoint );

        Response resp = given()
                .queryParam("page", 2).
                when().get(baseURI+endpoint);

        System.out.println(resp.body().asString());
        int actualStatus= resp.statusCode();
        assertEquals(actualStatus,201);
    }

    //soft assertion vs hard assertion
   @Test
    public void softAssertion(){
      //  SoftAssert softAssertion= new SoftAssert();
        System.out.println("softAssert");
        softAssertion.assertTrue(false,"test fails");
        System.out.println("SoftyAssert");
        softAssertion.assertAll();
    }

    @Test
    public void hardAssertion(){
        System.out.println("hardAssert");
        Assert.assertTrue(false);
        System.out.println("hardAssert2");
    }

    //WRAPPER CLASS

    @Test(groups = "SmokeSuite")
    public void validateSoftAssertionViaWrappperClass() {
        baseURI = "https://reqres.in/api";
        Response resp = given()
                .queryParam("page", 2).
                when().
                get("/users").
                then().
                statusCode(200)
                .extract().response();

        System.out.println("Response object: " + resp);
        System.out.println("Status code: " + resp.getStatusCode());
        System.out.println("Status enum: " + StatusCode.SUCCESS);
        resp.then().body("data", hasSize(6));

        softAssertion.assertEquals(resp.getStatusCode(), StatusCode.SUCCESS.code,"Status Code is not  200");
        System.out.println("Wrapper object: " + softAssertion);
        System.out.println("Internal SoftAssert: " + softAssertion.getClass());
        System.out.println("Status code: " + resp.getStatusCode());
        System.out.println("Expected code: " + StatusCode.SUCCESS.code);
        softAssertion.assertAll();
        System.out.println("Validated Soft Assertion ");
    }


    //DATA PROVIDER
    @DataProvider(name = "testdata")
    public Object[][] testData() {
        return new Object[][] {
                {"1", "John"},
                {"2", "Jane"},
                {"3", "Bob"}
        };
    }
    //passing same name of dataprovider to be used
    //passing parameters which are declared in object array
    @Test(dataProvider = "testdata")
    @Parameters({"id", "name"})
    public void testEndpoint(String id, String name) {
        given()
                .queryParam("id", id)
                .queryParam("name", name)
                .when()
                .get("https://reqres.in/api/users")
                .then()
                .statusCode(200);
    }





}
