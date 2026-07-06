package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	FileInputStream fis;
	Properties prop;
	
	public ConfigReader() throws IOException 
	{
		fis= new FileInputStream("./src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fis);
		
		
	}
	public String getBrowser() 
	{
		String brwsr= prop.getProperty("browser");
		return brwsr;
	}
	public String getURL() 
	{
		String url=prop.getProperty("url");
		return url;
	}
	public String getEmail() 
	{
		String eMail=prop.getProperty("email");
		return eMail;
	}
	public String getPassword() 
	{
		String pwd=prop.getProperty("password");
		return pwd;
	}

}
