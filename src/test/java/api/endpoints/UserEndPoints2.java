package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.response.Response;

//created this class to perform Create , Read , Update , Delete requests to User endpoint
//2nd way of accessing urls using properties file
public class UserEndPoints2 {
	
	//New method to access/Load properties file
	static ResourceBundle getUrl(){
		ResourceBundle routes= ResourceBundle.getBundle("routes"); //Here no need to specify path because this method looks in resources folder only so specify name
	    return routes;
	}	
	
	public static Response createUser(User payload) {
		String pt_url = getUrl().getString("post_url");
		
		Response respose = given()
		    .contentType("application/json")
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .body(payload)
		    
		.when()
		    .post(pt_url);
		
		return respose;
	}
	
   public static Response readUser() {
	   
	   String gt_url = getUrl().getString("get_url");
		
		Response respose = given()
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .queryParam("page", 2)
		     
		.when()
		    .get(gt_url);
		
		return respose;
	}
   
   public static Response updateUser(User payload,String userId) {
	   
	   String put_url = getUrl().getString("put_url");
		
		Response respose = given()
		    .contentType("application/json")
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .body(payload)
		    .pathParam("userId", userId)
		    
		.when()
		    .put(put_url);
		
		return respose;
	}
   
   public static Response deleteUser(String userId) {
	   
	   String dt_url = getUrl().getString("delete_url");
		
		Response respose = given()
		    .header("x-api-key", "reqres_ce5f30a4309f4b649cf85bb8738bdcb9")
		    .pathParam("userId", userId)
		    
		.when()
		    .delete(dt_url);
		
		return respose;
	}

}
