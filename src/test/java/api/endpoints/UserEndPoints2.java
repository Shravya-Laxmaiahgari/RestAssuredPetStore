package api.endpoints;

import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 {
	
	//method to get url's from properties file
	static ResourceBundle getUrl(){
		
		ResourceBundle routes = ResourceBundle.getBundle("routes"); //Load the properties file
		return routes;
	}
	
	public static Response createUser(User payload)
	{
		String postUser_Url = getUrl().getString("postUser_Url");
		
		 Response response= given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		
		.when()
			.post(postUser_Url);
		
		 return response;
	}
	
	public static Response readUser(String userName)
	{
		String getUser_Url = getUrl().getString("getUser_Url");
		
		 Response response= given()
				 				.pathParam("username", userName)		
		.when()
			.get(getUser_Url);
		 
		 return response;
	}
	
	public static Response updateUser(User payload, String userName)
	{
		String updateUser_Url = getUrl().getString("updateUser_Url");
		
		 Response response= given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(payload)
		
		.when()
			.put(updateUser_Url);
		
		 return response;
	}
	
	public static Response deleteUser(String userName)
	{
		String deleteUser_Url = getUrl().getString("deleteUser_Url");
		
		 Response response= given()
				 				.pathParam("username", userName)		
		.when()
			.delete(deleteUser_Url);
		 
		 return response;
	}


}
