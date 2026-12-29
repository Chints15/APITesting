package userManagement;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import  org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class getUsers {

    @Test
    public void getUserData() {
        given().
                when().
                get("https://reqres.in/api/users?page=2").
                then().
                assertThat().statusCode(200);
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
        baseURI = "https://reqres.in/api";

        Response resp = given().queryParam("page", 2).
                        when().get();

        System.out.println(resp.body().asString());
    int actualStatus= resp.statusCode();
    assertEquals(actualStatus,200);
    }

    @Test
    public void validateResponseBodyGetPathPara()
    {
        String raceSeasonValue= "2017";
        Response resp= given().pathParams("raceSeason",raceSeasonValue)
                .when()
                .get("http://ergast.com/api/f1/{raceSeason}/circuits.json");

        int actualStatusCode= resp.statusCode();
        assertEquals(actualStatusCode,404);
        System.out.println(resp.body().asString());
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

        assertEquals(resp.getStatusCode(), 204);
        System.out.println("=================================");

    }

}
