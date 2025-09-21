package api.endpoints;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import api.payload.User;
//Created for perform Create, Retrieve, update and delete

public class UserEndPoints {

	
	
	// Create User (POST)
    public static Response createUser(User payload) {
        Response response= given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(payload)
                .when()
                    .post(Routes.post_url); 
    return response;    
    }
    

	// Get User (get)
    public static Response readUser(String userName)
    {
        Response response= given()
                    .pathParam("username",userName)
                .when()
                    .get(Routes.get_url);
    return response;      
    }
    
    
 // Update User (put)
    public static Response updateUser(String userName,User payload) {
        Response response= given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .pathParam("username",userName)
                    .body(payload)
                .when()
                    .put(Routes.update_url); 
    return response;    
    }
    
 // Get User (get)
    public static Response deleteUser(String userName)
    {
        Response response= given()
                    .pathParam("username",userName)
                .when()
                    .get(Routes.delete_url);
    return response;      
    }
}



