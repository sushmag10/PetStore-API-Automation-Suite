package api.test;

  import org.apache.logging.log4j.LogManager;
	import org.apache.logging.log4j.Logger;
	import org.testng.Assert;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	import com.github.javafaker.Faker;

	import api.endpoints.Userendpoints;
import api.endpoints.Userendpoints2;
import api.payload.User;
	import io.restassured.response.Response;

	public class UserTests_properties {
		
		Faker faker;
		User userPayload;
		
		public Logger logger;

		@BeforeClass
		
		public void setUp() {
			
			faker = new Faker();
			userPayload = new User();
			
			userPayload.setId(faker.idNumber().hashCode());
			userPayload.setUsername(faker.name().username());
			userPayload.setFirstname(faker.name().firstName());
			userPayload.setLastname(faker.name().lastName());
			userPayload.setEmail(faker.internet().safeEmailAddress());
			userPayload.setPassword(faker.internet().password(8, 10));
			userPayload.setPhone(faker.phoneNumber().cellPhone());
			
			//logs
			logger = LogManager.getLogger(this.getClass());
			
			
			
		}
			
			@Test(priority=1)
			
			public void createUserTest() {
				
				logger.info("Creating User");
				Response response = Userendpoints2.createUser(userPayload);
				response.then().log().all();
				Assert.assertEquals(response.getStatusCode(),200);
				logger.info("*************End of createUserTest***********************");
			
			}
			
			
			@Test(priority=2,dependsOnMethods="createUserTest")
			
			public void getUserTest() {
				logger.info("Retrieving User");	
			Response response =	Userendpoints2.readUser(this.userPayload.getUsername());
			response.then().log().all();
			Assert.assertEquals(response.getStatusCode(),200);
			logger.info("*************End of getUserTest***********************");
			}
			
			@Test(priority=3,dependsOnMethods="createUserTest")
			
			public void updateUserTest() {
				
				//update data using payload
				logger.info("Updating User");	
				userPayload.setFirstname(faker.name().firstName());
				userPayload.setLastname(faker.name().lastName());
				userPayload.setEmail(faker.internet().safeEmailAddress());
				
				Response response = Userendpoints2.updateUser(this.userPayload.getUsername(), userPayload);
				response.then().log().body();
				Assert.assertEquals(response.getStatusCode(),200);
				
				//checking data after update
				Response response_afterupdate =	Userendpoints2.readUser(this.userPayload.getUsername());
				Assert.assertEquals(response_afterupdate.getStatusCode(),200);
				response_afterupdate.then().log().all();
				logger.info("*************End of updateUserTest***********************");
			
			}
			
			@Test(priority=4,dependsOnMethods="createUserTest")
			
			public void deleteUserTest() {
				logger.info("Deleting User");
				Response response = Userendpoints2.deleteUser(this.userPayload.getUsername());
				response.then().log().body();
				Assert.assertEquals(response.getStatusCode(),200);
				logger.info("*************End of deleteUserTest***********************");
				
			}

		}
	