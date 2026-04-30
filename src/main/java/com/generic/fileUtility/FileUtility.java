package com.generic.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public String getDataFromPropertyFile(String key) throws IOException {
		
		FileInputStream fs = new FileInputStream("./configAppData/commonData.properties");
		Properties p = new Properties();
		p.load(fs);
		String value = p.getProperty(key);
		return value;
		
	}
}
