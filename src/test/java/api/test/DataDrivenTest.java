package api.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest {

	 static List<String> userIds = new ArrayList<>();
	 
	@Test(priority=1,dataProvider="Data",dataProviderClass = DataProviders.class) //if DataProvides are in same class then no need tp provide 3rd parameter
	public void testPostUser(String fullName ,String job){
		
		User userPayload = new User();
		
		userPayload.setFullName(fullName);
		userPayload.setJob(job);
		
		Response response= UserEndPoints.createUser(userPayload);
		AssertJUnit.assertEquals (response.getStatusCode(),201);
		
		String res_id = response.jsonPath().getString("id");
		userIds.add(res_id);
		
		System.out.println(res_id);
		
	}
	
	@Test(priority=2)
	public void deleteDDRequest() {
		for(int i=0;i<userIds.size();i++) {
			Response res = UserEndPoints.deleteUser(userIds.get(i));
			AssertJUnit.assertEquals(res.getStatusCode(), 204);
		}
	}
}
