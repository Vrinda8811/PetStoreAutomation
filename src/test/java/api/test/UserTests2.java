package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import com.github.javafaker.Faker;
import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;

public class UserTests2 {

	
	Faker faker;
	User userPayload;
	
	public Logger logger;
	@BeforeClass
	public void setUp()
	{
		faker =new Faker();
		userPayload= new User();
		userPayload.setId(faker.idNumber().hashCode());
		 userPayload.setUsername(faker.name().username());
	        userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().emailAddress());
	        userPayload.setPassword(faker.internet().password(8, 16)); // min 8, max 16 chars
	        userPayload.setPhone(faker.phoneNumber().cellPhone());
	        
	        //Logs
	        logger= LogManager.getLogger(this.getClass());
	}
	@Test(priority=1)
	public void testPostUser()
	{
		logger.info("**************  Creating a user  *******************");
		Response response= UserEndPoints2.createUser(userPayload);
        response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("**************  User is created  *******************");

	}
	
	//@Test(priority=2)
	public void testGetUserByName()
	{
		logger.info("**************  Reading user Info  *******************");

		Response response= UserEndPoints2.readUser(this.userPayload.getUsername());
        response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("**************  User info is displayed  ***************");

	}	
	
@Test(priority=3)
	public void testUpdateUserByName()
	{
		logger.info("************** Updating user *******************");

		 userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().emailAddress());
		Response response= UserEndPoints2.updateUser(this.userPayload.getUsername(),userPayload);
        response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		logger.info("**************  User is updated  *******************");

	}
	
@Test(priority=4)
	public void testDeleteUserByName()
	{
		logger.info("**************  Deleting user *******************");

		 userPayload.setFirstName(faker.name().firstName());
	        userPayload.setLastName(faker.name().lastName());
	        userPayload.setEmail(faker.internet().emailAddress());
		Response response= UserEndPoints2.deleteUser(userPayload.getUsername());
        response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
		logger.info("**************  User is deleted *******************");

	}
	
    }




