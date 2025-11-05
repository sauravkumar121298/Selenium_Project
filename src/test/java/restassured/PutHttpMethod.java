package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PutHttpMethod {
    @Test
    public void verifyPut(){
        RestAssured.baseURI="https://reqres.in/api/users";

        JSONObject js=new JSONObject();
        js.put("fname","Saurav");
        js.put("lname","Kumar");
        js.put("Company","ef tech");

        RestAssured
                .given()
                .header("content-type", ContentType.JSON)
                .header("x-api-key","reqres-free-v1")
                .body(js.toString())
                .when()
                .log().all()
                .put("/2")
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_OK)
                .assertThat()
                .body("fname", Matchers.equalTo( "Saurav"),
                        "lname", Matchers.equalTo( "Kumar"),
                        "Company", Matchers.equalTo( "ef tech"));



    }
}
