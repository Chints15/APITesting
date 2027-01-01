package userManagement;

import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.SoftAssertionUtils;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class getErgast {

    SoftAssertionUtils softAssertion;

    @BeforeMethod
    public void setup() {
        softAssertion = new SoftAssertionUtils();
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


}
