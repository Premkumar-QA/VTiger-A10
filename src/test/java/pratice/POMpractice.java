package pratice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepo.LoginPage;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;

public class POMpractice {

	public static void main(String[] args) throws IOException {

		PropertiesUtility pUtil =new PropertiesUtility();
		SeleniumUtility sUtil=new SeleniumUtility();
		String URL=pUtil.getDateFromProeprties("url");
		String UN=pUtil.getDateFromProeprties("username");
		String PWD=pUtil.getDateFromProeprties("password");
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		sUtil.accessApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		sUtil.closeBrowser(driver);
	}

	}
