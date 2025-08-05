package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlaceAPI;
import pojo.Location;

public class TestDataBuild 
{
	public AddPlaceAPI addPlace()
	{
		
	AddPlaceAPI ap = new AddPlaceAPI();
	ap.setAccuracy(50);
	ap.setName("Frontline house");
	ap.setPhone_number("(+91) 983 893 3937");
	ap.setAddress("29, side layout, cohen 09");
	ap.setLanguage("French-IN");
	ap.setWebsite("http://google.com");
	
	Location l = new Location();	
	l.setLat(-38.383494);
	l.setLng(33.427362);
	ap.setLocation(l);
	
	List<String> tp = new ArrayList<>();
	tp.add("shoe park");
	tp.add("shop");
	ap.setTypes(tp);			 
	return ap;
	}
	

}
