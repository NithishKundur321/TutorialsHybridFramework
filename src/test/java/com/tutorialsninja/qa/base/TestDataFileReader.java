package com.tutorialsninja.qa.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestDataFileReader 
{
	public String getProperty(String key) {
        String filePath = System.getProperty("user.dir") +
                "\\src\\main\\java\\com\\tutorialsninja\\qa\\testdata\\testdata.properties";

        Properties prop = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file from: " + filePath, e);
        }

        String value = prop.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in file.");
        }
        return value;
    }

}
