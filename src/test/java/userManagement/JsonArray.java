package userManagement;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import utils.JsonReader;

import java.io.IOException;

import static io.restassured.RestAssured.given;

public class JsonArray {

    //FETCHING DATA FROM JSON FILE
    @Test
    public void validateJSONArray() throws IOException {
        JSONArray users = JsonReader.getJSONArray(
                "resources/TestData/complexTestData.json",
                "users"
        );

        // Fetch the first user object from the array.
        JSONObject user = users.getJSONObject(0);

        // Extract basic user information.
        int id = user.getInt("id");
        String name = user.getString("name");
        String email = user.getString("email");

        // Fetch the nested address object.
        JSONObject address = user.getJSONObject("address");

        // Extract city from the address object.
        String city = address.getString("city");

        // Fetch the nested company object.
        JSONObject company = user.getJSONObject("company");

        // Extract company name.
        String companyName = company.getString("name");

        // Print extracted information.
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);
        System.out.println("Company: " + companyName);
    }

//USING PRODUCTS JSON FILE
    @Test
    public void validateJSONArray1() throws IOException {
        JSONArray products = JsonReader.getJSONArray(
                "resources/TestData/products.json",
                "products"
        );

        // Fetch the first user object from the array.
        for (int i = 0; i <products.length(); i++) {

            JSONObject product = products.getJSONObject(i);
            // Extract basic user information.
            int id = product.getInt("id");
            String name = product.getString("name");


            // Print extracted information.
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);

        }
    }

    @Test
    public void createPostUsingExternalJson() throws IOException {

        String requestBody = JsonReader.getJsonAsString(
                "resources/TestData/requestBody.json"
        );

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/posts");

        response.then().statusCode(201);

        System.out.println(response.asPrettyString());
    }

    //POST OPERATION USING EXTERNAL JSON FILE
    @Test
    public void updatePostUsingExternalJson() throws IOException {

        String requestBody = JsonReader.getJsonAsString(
                "resources/TestData/requestBody.json"
        );

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .put("/posts/1");

        response.then().statusCode(200);

        System.out.println(response.asPrettyString());
    }

    //PUT OPERATION USING EXTERNAL JSON FILE
    @Test
    public void updatePutUsingExternalJson() throws IOException {

        String requestBody = JsonReader.getJsonAsString(
                "resources/TestData/requestBody.json"
        );

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .put("/posts/1");

        response.then().statusCode(200);

        System.out.println(response.asPrettyString());
    }

    //PATCH OPERATION USING EXTERNAL JSON FILE
    @Test
    public void updatePostUsingPatch() throws IOException
    {

        String requestBody = JsonReader.getJsonAsString(
                "resources/TestData/patchRequestBody.json"
        );

        Response response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .patch("/posts/1");

        response.then().statusCode(200);

        System.out.println(response.asPrettyString());
    }
}