package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class PathQueryparams {
	
	@Test
	public void testPathQueary() {
		
		given()
		.pathParam("mypath","users")
		.queryParam("page",2)
		.queryParam("id",5)
		.when()
		.get("https://reqres.in/api/{mypath}")
		.then()
		.statusCode(403)
		.log().all();
	}

}
