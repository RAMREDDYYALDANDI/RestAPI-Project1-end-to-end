package stepdefinitions;

import io.cucumber.java.en.*;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

import Resources.APIResources;
import Resources.TestDataBuild;
import Resources.Utils;

public class stepdefinitions extends Utils{
	
	RequestSpecification res;
	ResponseSpecification respo;
	Response response;
	static String place_Id;
	RequestSpecification resq;
	
	TestDataBuild data  = new TestDataBuild();

	@Given("Add Place Payload {string} {string} {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {
		
		res = given().spec(requestspecification()).body(data.AddPlacePayload(name, language, address));
		
	   
	}
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
		APIResources resourceEnum = APIResources.valueOf(resource);
		System.out.println(resourceEnum.getresource());
		
		respo = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if(method.equalsIgnoreCase("Post")) {
			response = res.when().post(resourceEnum.getresource())
					.then().spec(respo).extract().response();
			}else if(method.equalsIgnoreCase("Get"))
			{
				response = res.when().get(resourceEnum.getresource())
						.then().spec(respo).extract().response();
			}
		
	    
	}
	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
		
		assertEquals(response.getStatusCode(),200);
	    
	}
	
	@Then("{string} in response body id {string}")
	public void in_response_body_id(String keyvalue, String ExpectedValue) {
		
		assertEquals(getJsonpath(response,keyvalue),ExpectedValue);
	    
	}
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String Expected, String resource) throws IOException {
		
		place_Id= getJsonpath(response,"place_id");
		
		 resq = given().spec(requestspecification()).queryParam("place_id", place_Id);
		 res=resq;
		 user_calls_with_http_request(resource,"Get");
		 String actualname = getJsonpath(response,"name");
		 System.out.println(actualname);
		 assertEquals(Expected,actualname);
		 
	    
	}
	@Given("DeletePlace payload")
	public void delete_place_payload() throws IOException {
	
		res = given().spec(requestspecification()).body(data.deleteplacepayload(place_Id));
	}




}
