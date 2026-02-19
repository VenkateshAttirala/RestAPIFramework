package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.response.Response;

//created this class to perform Create , Read , Update , Delete requests to User endpoint

public class UserEndPoints {
	
	public static Response createUser(User payload) {
		
		Response respose = given()
		    .contentType("application/json")
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .body(payload)
		    
		.when()
		    .post(Routes.post_url);
		
		return respose;
	}
	
   public static Response readUser() {
		
		Response respose = given()
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .queryParam("page", 2)
		    
		  
		.when()
		    .get(Routes.get_url);
		
		return respose;
	}
   
   public static Response updateUser(User payload,String userId) {
		
		Response respose = given()
		    .contentType("application/json")
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .body(payload)
		    .pathParam("userid", userId)
		    
		.when()
		    .put(Routes.put_url);
		
		return respose;
	}
   
   public static Response deleteUser(String userId) {
		
		Response respose = given()
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .pathParam("userid", userId)
		    
		.when()
		    .delete(Routes.delete_url);
		
		return respose;
	}

}
