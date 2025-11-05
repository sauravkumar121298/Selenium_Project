package restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PostHttpMethod {
    @Test
    public void verifyPost(){
        RestAssured.baseURI="https://reqres.in/api/users";
        SoftAssert sf=new SoftAssert();
        JSONObject js=new JSONObject();
        js.put("fname","Saurav");
        js.put("lname","Prasad");
        js.put("Company","ef tech");

        Response rs=RestAssured
                .given()
                .header("content-type", ContentType.JSON)
                .header("x-api-key","reqres-free-v1")
                .body(js.toString())
                .when()
                .log().all()
                .post()
                .then()
                .log().all()
                .statusCode(HttpStatus.SC_CREATED)
                .extract().response();
        sf.assertEquals(rs.jsonPath().getString("fname"),"Saurav");
        sf.assertEquals(rs.jsonPath().getString("lname"),"Prasad");
        sf.assertEquals(rs.jsonPath().getString("Company"),"ef tech");
        sf.assertNotNull(rs.jsonPath().getString("id"));
        sf.assertAll();

    }
}
