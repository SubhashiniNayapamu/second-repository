package day1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class httprequest {
	
	@Test(priority=1)
	public void getuser() {
		given()
		.when()
		.get("https://api.freeapi.app/api/v1/ecommerce/products?page=1&limit=10")
		.then()
		.statusCode(200)
		.log().all();
	}



    @Test(priority=2)
    public void createuser() {
    	HashMap hm = new HashMap();
    	//hm.put("name","subbu");
    	//hm.put("job","learner");
    	hm.put("quality",4);
    	
    	given()
    	.contentType("application/json")
    	.body(hm)
    	.when()
    	.post("https://api.freeapi.app/api/v1/ecommerce/cart/item/649e7bfcdbf96264731f57e0")
    	.then()
    	.statusCode(401)
    	.log().all();
    	
    }
    
    @Test(priority=3)
    public void updateuser() {
    	HashMap hm = new HashMap();
    	hm.put("couponCode","redbus100");
    	hm.put("discountValue", "1234567");
    	hm.put("name", "sunny");
    	
    	
    	given()
    	.contentType("application/json")
    	.body(hm)
    	.when()
    	.patch("https://api.freeapi.app/api/v1/ecommerce/coupons/648850c3718cdeb85439aefc")
    	.then()
    	.statusCode(401)
    	.log().all();
    	
    }
    
    @Test(priority=4)
    public void deleteuser() {
    	given()
    	
    	.when()
    	.delete("https://api.freeapi.app/api/v1/ecommerce/addresses/647af1707396af90865b0edd")
    	.then()
    	.statusCode(401)
    	.log().all();
    	
    }
    
    
}
