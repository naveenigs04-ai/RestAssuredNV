package api.endpoints;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

import api.payloads.userpojo;

public class userendpoints {
	
	
//	public void creatuser()
//	{
//
//	 RequestSpecification Req= new RequestSpecBuilder().setBaseUri(routies.posturl).addHeader("accept", "application/json")
//		.addHeader("Content-Type", "application/json").build();
//	 
//	 //ResponseSpecification  Resp =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
//	 
//	 ResponseSpecification resp=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
//	 
//
//	 HashMap<String ,Object> rl= new HashMap<>();
//	 rl.put("id", 3232);
//	 rl.put("username", "Johnking");
//	 rl.put("firstName", "John");
//	 rl.put("lastName", "king");
//	 rl.put("email", "Johnking@example.com");
//	 rl.put("password", "useittoo");
//	 rl.put("phone", "knaklkld");
//	 rl.put("userStatus", 66);
//	  RequestSpecification Res =given().spec(Req).body(rl);
//	.when().post()	 
//	 
//	}

		public static Response createuser(userpojo payload)
		{
		
			Response resp=given().log().all()
					.header("accept","application/json")
					.header("Content-Type","application/json")
			.body(payload)
			.when().post(routies.posturl);
			 return resp;
			
			//System.out.println(resp);	
			
		}
		
		public static Response getuser(String userName)
		{
		
			Response resp=given().log().all()
								.pathParam("username", userName)
			.when().get(routies.geturl);
			 return resp;
		}
		
		public static Response updateuser(String userName, userpojo payload)
		{
		
			Response resp=given().log().all().header("accept","application/json")
					.header("Content-Type","application/json")
					.pathParam("username", userName)
					
			.body(payload)
			.when().put(routies.updateurl);
			 return resp;
		}
		
		public static Response deleteuser(String userName)
		{
		
			Response resp=given()
					.pathParam("username", userName)
			.when().delete(routies.deleteurl);
			 return resp;
		}
		
}

