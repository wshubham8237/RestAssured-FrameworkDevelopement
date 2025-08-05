package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utility {
	
	RequestSpecification req;
	ResponseSpecification resAddPlace;
	
	public RequestSpecification requestSpecification() throws IOException
	{
	
		PrintStream log=new PrintStream(new FileOutputStream("logging.txt")); //for logging purpose
		 req = new RequestSpecBuilder()
				.setBaseUri(getGlobalValue("baseUrl"))
				.setContentType(ContentType.JSON)
				.addQueryParam("key", "qaclick123")
				.addFilter(RequestLoggingFilter.logRequestTo(log)) //for request logging purpose
				.addFilter(ResponseLoggingFilter.logResponseTo(log))//for response logging purpose
				.build();
		 return req;
	}
	
	public static String getGlobalValue(String key) throws IOException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Users\\ShubhamWatile\\eclipse-workspace\\RestAssured-FrameworkDev"
				+ "\\src\\test\\java\\resources\\global.properties");
		prop.load(fis);
		return prop.getProperty(key);
	
		
		
	}

}
