package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;

import org.testng.annotations.Parameters;

import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;

public class BaseClass {
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public JavaUtitlity jUtil=new JavaUtitlity();
	public WebDriver driver;
	public static WebDriver sDriver; // only for Listeners

@BeforeSuite(alwaysRun=true)
public void createDBConnection() {
	System.out.println("DB Connection Created");
}
@Parameters("browser")
@BeforeClass(alwaysRun=true)
public void browserLaunch(@Optional("chrome")String Browser) throws IOException{
	if(Browser.equals("chrome"))
		driver=new ChromeDriver();
	else if(Browser.equals("edge")) {
		System.setProperty("webdriver.edge.driver",".\\src\\main\\resources\\Driver\\msedgedriver.exe");
		driver=new EdgeDriver();
	}
	else if(Browser.equals("firefox"))
		driver=new FirefoxDriver();
	else
		driver=new ChromeDriver();
	sDriver=driver;  // initializing the Static Driver with Actual Driver
	sUtil.maximizeWindow(driver);
	sUtil.implicitWait(driver, 20);
	String URL=pUtil.getDateFromProeprties("url");
	sUtil.accessApplication(driver, URL);
	System.out.println("Browser Launched Successfully");
}
@BeforeMethod(alwaysRun=true)
public void loginOperation() throws IOException {
	String UN=pUtil.getDateFromProeprties("username");
	String PWD=pUtil.getDateFromProeprties("password");
	LoginPage lp= new LoginPage(driver);
	lp.loginToApplication(UN, PWD);
	System.out.println("Login Done Successfully");
}
@AfterMethod(alwaysRun=true)
public void	logoutOperation() throws InterruptedException {
	HomePage hp = new HomePage(driver);
	hp.signOutOperation(driver);
	System.out.println("Logout Done Successfully");
}
@AfterClass(alwaysRun=true)
public void closeBrowser() {
	sUtil.closeBrowser(driver);
	System.out.println("Browser Closed Successfully");
}
@AfterSuite(alwaysRun=true)
public void closeDBConnection() {
	System.out.println("DB Connection Closed");
}
}