package day3;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;


public class cookies {
	@Test
	public void testcookies() {
		
		 Response  res =given()
				 
		.when()
		.post("http://www.google.com/");
		
		 //get single cookie info
	String  cookies_valu =res.getCookie("NID");
		 System.out.println("value of cookies is-----> "+cookies_valu);
		 //get all cookies info
	Map<String,String> cookies_value=res.getCookies();
	
	//System.out.println(cookies_value.keySet());
	for(String k:cookies_value.keySet()) {
		 String cookies_values  =res.getCookie(k);
		 System.out.println(k+ "     "+cookies_values );
		
	}
		
		//.then()
		//.log().cookies();
		
	}

}
