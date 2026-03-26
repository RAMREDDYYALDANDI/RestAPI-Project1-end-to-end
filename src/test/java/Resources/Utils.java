package Resources;

import java.io.FileInputStream;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	
	public Properties prop;
	JsonPath js;
	public static RequestSpecification respec;
	
	public RequestSpecification requestspecification() throws IOException
	{
		if(respec==null) {
		PrintStream log= new PrintStream("logging.text");
		respec = new RequestSpecBuilder().setBaseUri(globalproperties("baseUrl"))
				.addQueryParam("key", globalproperties("key"))
				.addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log))
				.setContentType(ContentType.JSON).build();
		return respec;
		}
		return respec;
		
	}
	
	public String globalproperties(String Key) throws IOException
	{
		prop = new Properties();
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/src/test/java/Resources/global.properties");
		prop.load(file);
		return prop.getProperty(Key);
		
	}
	
	public String getJsonpath(Response response,String key)
	{
		String responcespec = response.asString();
		js = new JsonPath(responcespec);
		return js.get(key).toString();
		
	}

}
