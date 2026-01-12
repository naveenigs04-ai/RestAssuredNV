package api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.userendpoints;
import api.payloads.userpojo;
import api.utilites.DataProviders;
import io.restassured.response.Response;

public class DDUsertest {
	
	@Test(priority=1,dataProvider="Data", dataProviderClass=DataProviders.class)
	public void postdata(String id, String username,String firstname, String lastname,String mail,String password,String phone,String userstatus)
	{
		 userpojo rl = new userpojo();
		 rl.setId(Integer.parseInt(id));
		 rl.setUsername(username);
		 rl.setFirstName(firstname);
		 rl.setLastName(lastname);
		 rl.setPassword(password);
		 rl.setPhone(phone);
		 rl.setUserStatus(Integer.parseInt(userstatus));
		 
		 
		Response Resp=userendpoints.createuser(rl);
		Assert.assertEquals(Resp.getStatusCode(), 200);
		
	}
	
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void getdata(String username)
	{
		Response Resp =userendpoints.deleteuser(username);
		Assert.assertEquals(Resp.getStatusCode(), 200);
	}
	
	
	
	

}
