package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {
	
	Faker faker; //To generate fake data each time
	User userPayload ; 
	String res_id ;
	
	public Logger logger;
	
	@BeforeClass
	public void setUp() {
		
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setFullName(faker.name().fullName());
		userPayload.setJob(faker.job().title());
		
		//logs
		logger = LogManager.getLogger(this.getClass());
	}

	@Test(priority=1)
	public void testPostUser() {
		logger.info("-------Creating User----------");
		Response res = UserEndPoints.createUser(userPayload);
		res.then().log().all();
		//res.then().statusCode(201);
		
		AssertJUnit.assertEquals(res.getStatusCode(), 201);
	
		//3 ways to access Id
		
	//	res_id = res.jsonPath().getInt("id");
	//	res_id = res.getBody().jsonPath().getInt("id");
		res_id = res.jsonPath().getString("id"); // if id is string

		System.out.println(res_id);
		logger.info("-------User Created----------");
		
	}
	
	@Test(priority=2)
	public void getUser() {
		logger.info("-------Reading User----------");
		Response res = UserEndPoints.readUser();
		res.then().log().all();
		
		AssertJUnit.assertEquals(res.getStatusCode(), 200);
		logger.info("-------Reading User Done----------");
	}
	
	@Test(priority=3)
	public void testPutUser() {
		logger.info("-------Updating User----------");
		//update the data
		userPayload.setJob(faker.job().title());
		
		Response res = UserEndPoints.updateUser(this.userPayload , res_id);
		res.then().log().all();
		
		
		Assert.assertEquals(res.getStatusCode(), 200);	
		logger.info("-------Updating User Done----------");
	}
	
	@Test(priority=4)
	public void testdeleteUser() {
		logger.info("-------Deleting User----------");
		Response res = UserEndPoints.deleteUser(res_id);
		AssertJUnit.assertEquals(res.getStatusCode(), 204);
		logger.info("-------Deleting User Done----------");
	}
	
	
	
	
}
