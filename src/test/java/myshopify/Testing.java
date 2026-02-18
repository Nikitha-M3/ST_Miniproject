package myshopify;




import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Testing {
WebDriver driver;
	
	@BeforeTest
	
	@org.testng.annotations.Parameters("browser")
	
	public void setup(String browser) {
		if(browser.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
		}
		else {
			driver=new EdgeDriver();
		}
	}
	
	@BeforeMethod
	public void url() {
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
	}
	
	/*@Test(priority = 0)
	public void register() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ab=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href=\"/register\"]")));
		ab.click();
		//driver.findElement(By.xpath("//a[@href=\"/register\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"gender-female\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"FirstName\"]")).sendKeys("niki");
		driver.findElement(By.xpath("//input[@id=\"LastName\"]")).sendKeys("m");
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("amitha9@gmail.com");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("1234567");
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys("1234567");
		driver.findElement(By.xpath("//input[@value=\"Register\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Continue\"]")).click();
		driver.findElement(By.xpath("//a[text()='Log out']")).click();
	}*/
	
	
	
	
	@Test(priority = 1)
	public void login() {
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.xpath("//input[@class=\"email\"]")).sendKeys("nikitha1@gmail.com");
		driver.findElement(By.xpath("//input[@class=\"password\"]")).sendKeys("1234567");
		driver.findElement(By.xpath("//input[@id=\"RememberMe\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
	}
	
	
	@Test(priority = 3)
	public void search() {
		driver.findElement(By.xpath("//input[@value=\"Search store\"]")).sendKeys("book");
		driver.findElement(By.xpath("//input[@value=\"Search\"]")).click();
		
	}
	
	@Test(priority = 4)
	public void cart() {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[@href=\"/digital-downloads\"][1]")).click();
		driver.findElement(By.xpath("//input[@value=\"Add to cart\"]")).click();
		
		
	}
	
	@Test(priority = 2)
	public void title() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String expectTitle="Demo Web Shop";

		String ActualTitle=driver.getTitle();

		Assert.assertEquals(ActualTitle, expectTitle, "page title does not match");	
	}
	
	
	@AfterTest
	public void close() {
		driver.quit();
	}

}
