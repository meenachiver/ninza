package ddt;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJson {

	public static void main(String[] args) throws IOException, ParseException 
	{
		JSONParser Jparse = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\Commondata.json");
		Object javaobj = Jparse.parse(reader);
		JSONObject obj = (JSONObject)javaobj;
		String value = obj.get("url").toString();
		System.out.println(value);
		
		
		

	}

}
