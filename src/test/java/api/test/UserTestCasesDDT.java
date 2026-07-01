package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.UserDataProvider;
import io.restassured.response.Response;

public class UserTestCasesDDT {
	
	@Test(priority = 1,dataProvider = "Data", dataProviderClass = UserDataProvider.class)
	public void test_CreateUser(String UserId,String UserName, String FirstName, String LastName, String Email, String Password, String Phone ){
		
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(UserId));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		userPayload.setEmail(Email);
		userPayload.setPassword(Password);
		userPayload.setPhone(Phone);
			
		Response response = UserEndPoints.createUser(userPayload);
		
		Assert.assertEquals(response.getStatusCode(),200);
		Assert.assertEquals(response.getHeader("Content-Type"), "application/json");
	}

	@Test(priority = 2, dataProvider = "UserName", dataProviderClass = UserDataProvider.class)
	public void test_DeleteUserByName(String UserName) {
		
		Response response = UserEndPoints.deleteUser(UserName);
		Assert.assertEquals(response.getStatusCode(),200);
	
	}
}
