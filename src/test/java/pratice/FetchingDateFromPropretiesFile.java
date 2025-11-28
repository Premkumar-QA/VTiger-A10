package pratice;

import java.io.FileInputStream;
import java.io.IOException;

import genericUtility.PropertiesUtility;

public class FetchingDateFromPropretiesFile {
	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Prem Abede\\OneDrive\\Documents\\Selenium Doc\\TestDate1.properties");
//		Properties pop=new Properties();
//		pop.load(fis);
//		String url=pop.getProperty("url");
//		System.out.println(url);
//		String name=pop.getProperty("username");
//		System.out.println(name);
//		String pwd=pop.getProperty("password");
//		System.out.println(pwd);
//		
//		WebDriver driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get(url);
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(name,Keys.TAB,pwd,Keys.ENTER);
		PropertiesUtility pUtil = new PropertiesUtility();
		String URL=pUtil.getDateFromProeprties("url");
		String UN=pUtil.getDateFromProeprties("username");
		System.out.println(URL);
		System.out.println(UN);
		
		
	}
}
