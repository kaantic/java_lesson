import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostmanEchoTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void testGetRequest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }

    @Test
    public void testPostFormData() {
        given()
                .contentType(ContentType.MULTIPART)
                .multiPart("param1", "value1")
                .multiPart("param2", "value2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.param1", equalTo("value1"))
                .body("form.param2", equalTo("value2"));
    }

    @Test
    public void testPostRawText() {
        String requestBody = "Hello, Postman!";
        given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(requestBody));
    }

    @Test
    public void testPutRequest() {
        Map<String, String> json = new HashMap<>();
        json.put("updated", "data");
        given()
                .contentType(ContentType.JSON)
                .body(json)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("json.updated", equalTo("data"));
    }

    @Test
    public void testPatchRequest() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"patch\":\"modified\"}")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("json.patch", equalTo("modified"));
    }

    @Test
    public void testDeleteRequest() {
        given()
                .queryParam("delete", "true")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("args.delete", equalTo("true"));
    }
}