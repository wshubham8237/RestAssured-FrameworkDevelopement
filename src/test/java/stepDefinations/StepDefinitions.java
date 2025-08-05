package stepDefinations;

import io.cucumber.java.en.Given;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlaceAPI;
import pojo.Location;
import resources.TestDataBuild;
import resources.Utility;

public class StepDefinitions extends Utility {
	
	RequestSpecification addPlaceAPIpayload;
	ResponseSpecification resAddPlace;
	Response response;
	
	@Given("Add Place Playload")
	public void add_place_playload() throws IOException {
		
		TestDataBuild data=new TestDataBuild();
		
		
		addPlaceAPIpayload = given().log().all().spec(requestSpecification()).body(data.addPlace());
		 resAddPlace = new ResponseSpecBuilder()
		    		.expectStatusCode(200)
		    		.expectContentType(ContentType.JSON)
		    		.build();
	}
	
	@When("user calls {string} with Post https method")
	public void user_calls_with_post_https_method(String apiName) {
		
		response = addPlaceAPIpayload.when()
				.post("maps/api/place/add/json")
				.then().log().all().spec(resAddPlace).extract().response();
		
		System.out.println(response.asString());
	}
	
	@Then("the API call got success with the status code {int}")
	public void the_api_call_got_success_with_the_status_code(Integer expectedStatusCode) {
		assertEquals(expectedStatusCode.intValue(), response.getStatusCode());
	}
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String expectedValue) {
	    
		String resString = response.asString();
		JsonPath js = new JsonPath(resString);
		String actualValue = js.getString(key);
		assertEquals(expectedValue, actualValue);
	}
}
