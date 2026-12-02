package apiTest;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SampleTestNgTest {

	@Test
	public void test1() {
		
		    given()
		        .baseUri("https://dummyjson.com")
		    .when()
		        .get("/products/1")
		    .then()
		        .assertThat()
		        .statusCode(200)
		        .body("id", equalTo(1))
		        .log().all();
		
	}

}
