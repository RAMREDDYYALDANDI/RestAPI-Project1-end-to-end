package stepdefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
	
	@Before("@DeletePlace")
	public void beforescenerio() throws IOException
	{
		stepdefinitions m = new stepdefinitions();
		
		if(stepdefinitions.place_Id==null) {
		m.add_place_payload("Rajinikanth", "NewZland", "America");
		m.user_calls_with_http_request("AddPlaceAPI", "POST");
		m.verify_place_id_created_maps_to_using("Rajinikanth", "GetPlaceAPI");
		}
	}

}
