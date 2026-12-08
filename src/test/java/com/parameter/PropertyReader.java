package com.parameter;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
	File file;
	FileInputStream fis;
	Properties property;
	
	public PropertyReader() {
		file = new File("src\\test\\resource\\PropertyData\\data.properties");
		try {
			fis = new FileInputStream(file);
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}
	property= new Properties();
	try {
		property.load(fis);
	}catch(IOException e) {
		e.printStackTrace();
	}
}
public String getProperty(String key) {
	return property.getProperty(key);
}
}
