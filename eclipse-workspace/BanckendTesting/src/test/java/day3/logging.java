package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class logging {
	
	@Test
	public void testlog() {
		given()
		.when()
		.get("http://www.google.com/")
		.then()
		//.log().all();
		//.log().headers();
		//.log().body();
		//.log().cookies();
		.log().status();
		
		
	}

}
