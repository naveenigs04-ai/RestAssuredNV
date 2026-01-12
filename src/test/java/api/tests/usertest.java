package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userendpoints;
import api.payloads.userpojo;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class usertest {
	
	Faker faker;
	userpojo userpayload;
	
	@BeforeClass
	
	public void setupdata()
	{
		faker = new Faker();
		userpayload = new userpojo();
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());	
		
	}
	
	
	
	@Test(priority=1)
	
	public void testpostuser()
	{
		Response resp=userendpoints.createuser(userpayload);
		
		resp.then().log().all();
		Assert.assertEquals(resp.statusCode(),200);
		String message= resp.jsonPath().get("message").toString();
		String Type= resp.jsonPath().get("type").toString();
		System.out.println(message);
		System.out.println(Type);

	}
	
	@Test(priority=2)
	public void testgetuser()
	{

		Response Resp=userendpoints.getuser(this.userpayload.getUsername());
		Resp.then().log().all();
		Assert.assertEquals(Resp.getStatusCode(), 200);
		
	}
	
	
	
	@Test(priority=3)
	public void testupdateuser()
	{
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
	 Response Resp1=userendpoints.updateuser(this.userpayload.getUsername(),userpayload);
	 Resp1.then().log().all();
	 Assert.assertEquals(Resp1.getStatusCode(), 200);
	 
	}
	 @Test(priority=4)
	public void testdeleteuser()
	{
		 Response resp=userendpoints.deleteuser(this.userpayload.getUsername());
		 resp.then().log().all();
		 Assert.assertEquals(resp.getStatusCode(), 200);
	
	}
	
	
}