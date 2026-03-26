package Resources;

import java.util.ArrayList;
import java.util.List;

import POJO.AddPlace;
import POJO.Location;

public class TestDataBuild {
	
	POJO.AddPlace p;
	
	public AddPlace AddPlacePayload(String name,String language,String address) {
		
		p = new POJO.AddPlace();
		p.setAccuracy(50);
		p.setAddress(address);
		p.setLanguage(language);
		p.setPhone_number("9000389944");
		p.setWebsite("https://rahulshettyacademy.com/practice");
		p.setName(name);
		
		List<String> myList =  new ArrayList<String>();
		myList.add("shoe park");
		myList.add("shop");
		p.setTypes(myList);
		
		//the same but it is not the list but it is double like float integer
		Location l = new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		
		//here are we ares sending the lat and lan
		p.setLocation(l);
		return p;
		
	}
	public String deleteplacepayload(String placeId)
	{
		return "{\r\n\"place_id\":\""+placeId+"\"\r\n}";
	}


}
