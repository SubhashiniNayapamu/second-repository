package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class Headers {
	
	@Test
	public void testheader() {
		
		given()
		
		.when()
		.get("http://www.google.com/")
		
		.then()
		.header("Content-Type","text/html; charset=ISO-8859-1")
		.and()
		.header("Content-Encoding","gzip")
		.and()
		.header("Server", "gws")
		//.log().all();
		.log().headers();
		
		
		
		
	}

}
