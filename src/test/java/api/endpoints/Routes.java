package api.endpoints;

/*
 Swagger URL           ----> https://petstore.swagger.io 
 
 * User Model
 Create User (POST)    ----> https://petstore.swagger.io/v2/user
 Get User details(GET) ----> https://petstore.swagger.io/v2/user/{username}
 Update User (PUT)	   ----> https://petstore.swagger.io/v2/user/{username}
 Delete User (DELETE)  ----> https://petstore.swagger.io/v2/user/{username}
 
 */

public class Routes {
	
	
	public static String base_Url = "https://petstore.swagger.io/v2";
	
	//User Model	
	public static String postUser_Url   = base_Url+"/user";
	public static String getUser_Url    = base_Url+"/user/{username}";
	public static String updateUser_Url = base_Url+"/user/{username}";
	public static String deleteUser_Url = base_Url+"/user/{username}";
	
	

}
