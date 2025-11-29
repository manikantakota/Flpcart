package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

	Properties pro;
	public ReadConfig()
	{
		File src = new File("./configuration\\config.properties");
		try
		{
			FileInputStream file = new FileInputStream(src);
			pro = new Properties();
			pro.load(file);
		}
		catch(Exception e)
		{
			System.out.println("Exception is: "+e.getMessage());
		}
	}
	public String url()
	{
		String url = pro.getProperty("url");
		return url;
	}
	public String cpath()
	{
		String cpath = pro.getProperty("cpath");
		return cpath;
	}
	public String fpath()
	{
		String fpath = pro.getProperty("fpath");
		return fpath;
	}
}
