package Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadData {

    public static String readPropertyFile(String value) throws FileNotFoundException {
        Properties prop = new Properties();
        FileInputStream file = new FileInputStream("/home/brsoft/IdeaProjects/SVM/TestData/config.properties");
        try {
            prop.load(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop.getProperty(value);
    }
}
