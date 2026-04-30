package com.generic.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	
	public String getDataFromJsonFile(String key) throws IOException, ParseException {
		
		FileReader fs = new FileReader("./configAppData/commonData.json");
		JSONParser parser = new JSONParser();
		Object parse = parser.parse(fs);
		JSONObject js = (JSONObject) parse;
		String value = (String) js.get(key);
		return value;
	}
}
