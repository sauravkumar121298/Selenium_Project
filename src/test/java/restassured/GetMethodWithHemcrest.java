package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

public class GetMethodWithHemcrest {
    @Test
    public void verifyGetHttpMethod() {
        RestAssured.baseURI = "https://reqres.in/api/users/";

        RestAssured
                .given()
                .header("content-Type", ContentType.JSON)
                .header("x-api-key", "reqres-free-v1")
                .when()
                .log().all()
                .get("/2")
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_OK)
                .assertThat()
                .body("data.id",Matchers.equalTo(2),//2 is int value
                        "data.first_name",Matchers.equalTo("Janet"),
                        "data.last_name",Matchers.equalTo("Weaver"));

    }
}
