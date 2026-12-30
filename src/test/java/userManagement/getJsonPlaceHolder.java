package userManagement;

import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.SoftAssertionUtils;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.hasSize;

public class getJsonPlaceHolder {

    SoftAssertionUtils softAssertion;

    @BeforeMethod
    public void setup() {
        softAssertion = new SoftAssertionUtils();
    }

    @Test
    public void valiateGetResponseBody() {
        //set base uri for the API
        baseURI = "https://jsonplaceholder.typicode.com";

        //Send GET Request & validate response body
        given().
                when()
                .get("/todos/1"). //setting endpoint
                then()
                .statusCode(200)
                .body(not(isEmptyString()))
                .body("title", equalTo("delectus aut autem")) //key against logic & its value
                .body("userId", equalTo(1));
    }

    @Test
    public void validateResponseHasItems() {
        //setting base uri for api
        baseURI = "https://jsonplaceholder.typicode.com";

        //send a get request & save the response in a variable
        Response response = given().
                when().get("/posts").
                then().extract()
                .response();

//Use hamcrest to check that the response body contains specific items
        assertThat(response.jsonPath().getList("title"), hasItems("sunt aut facere repellat provident occaecati excepturi optio reprehenderit", "qui est esse"));
    }


    @Test
    public void validateResponseHasSize() {
        baseURI = "https://jsonplaceholder.typicode.com";

        Response resp = given()
                .when().get("/comments")
                .then().extract().response();

        //use hamcrest to check the response body has a specifi size
        assertThat(resp.jsonPath().getList("id"), hasSize(500));
    }

    @Test
    public void test() {
        baseURI = "https://jsonplaceholder.typicode.com";

        Response resp = given()
                .when().get("/comments?postId=1")
                .then().extract().response();
        //use hamcrest to check that the response body contains items in a specific orde
        List<String> expectedEmails = Arrays.asList("Eliseo@gardner.biz", "Jayne_Kuhic@sydney.com", "Nikita@garfield.biz", "Lew@alysha.tv", "Hayden@althea.biz");
        assertThat(resp.jsonPath().getList("email"), contains(expectedEmails.toArray(new String[0])));
    }


}
