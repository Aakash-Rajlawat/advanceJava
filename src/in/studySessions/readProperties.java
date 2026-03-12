package in.studySessions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class readProperties {
     static void main (String[] args) throws Exception {

         File f = new File("src/in/studySessions/dbDemo.properties");

         FileInputStream fis = new FileInputStream(f);

         Properties p = new Properties();
         p.load(fis);

         System.out.println(p.getProperty("db.username"));
         System.out.println(p.getProperty("db.password"));
         System.out.println(p.getProperty("db.url"));

    }





}
