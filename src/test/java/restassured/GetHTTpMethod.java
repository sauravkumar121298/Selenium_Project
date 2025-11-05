package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetHTTpMethod {
    @Test
     public void verifyGetHttpMethod(){
        RestAssured.baseURI="https://reqres.in/api/users/";
       SoftAssert sf=new SoftAssert();
        Response re=RestAssured
                .given()
                .header("content-Type", ContentType.JSON)
                .header("x-api-key","reqres-free-v1")
                .when()
                .log().all()
                .get("/2")
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_OK)
                .extract().response();
        sf.assertEquals(re.jsonPath().getInt("data.id"),2);
        sf.assertEquals(re.jsonPath().getString("data.first_name"),"Janet");
        sf.assertEquals(re.jsonPath().getString("data.last_name"),"Weaver");
        sf.assertAll();

     }
}
