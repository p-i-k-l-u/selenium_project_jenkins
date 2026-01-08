//package utils;
//
//import java.io.InputStream;
//import java.util.Properties;
//
//public class ConfigReader {
//
//    private static Properties prop = new Properties();
//
//    static {
//        try {
//            InputStream input =
//                    ConfigReader.class
//                            .getClassLoader()
//                            .getResourceAsStream("config.properties");
//            prop.load(input);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static String getProperty(String key) {
//        return prop.getProperty(key);
//    }
//}


// ---------------------------------------------------------------


package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;

    public static void initConfig() {
        try {
            prop = new Properties();
            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}

