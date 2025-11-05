package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetHttpwithQuery {
    @Test
    public void verifyGetMethod(){
        RestAssured.baseURI="https://reqres.in/api/users";
        SoftAssert sf= new SoftAssert();
        Response rs= RestAssured
                .given()
                .header("content-type", ContentType.JSON)
                .header("x-api-key","reqres-free-v1")
                .queryParam("page",2)
                .when()
                .log().all()
                .get()
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_OK)
                .extract().response();
        sf.assertEquals(rs.jsonPath().getString("page"),"2");
        sf.assertEquals(rs.jsonPath().getString("per_page"),"6");
        sf.assertEquals(rs.jsonPath().getString("data[0].id"),"7");
        sf.assertEquals(rs.jsonPath().getString("data[0].first_name"),"Michael");
        sf.assertEquals(rs.jsonPath().getString("data[0].last_name"),"Lawson");
        sf.assertEquals(rs.jsonPath().getString("data[5].id"),"12");
        sf.assertAll();

    }
}
