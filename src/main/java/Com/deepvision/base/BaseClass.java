package Com.deepvision.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	protected Properties prop;
	protected WebDriver driver;

	@BeforeSuite
	public void loadConfig() throws IOException {
		// load the configuration file
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);

	}

	@BeforeMethod
	public void setup() throws IOException {
		System.out.println("setting up webdriver for:" + this.getClass().getSimpleName());
		launchbrowser();
		Confiurebrowser();
		staticWait(2);

	}

	// initialize the webDriver based on the browser defined in config.properties
	// file
	private void launchbrowser() {
		String browser = prop.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("chrome")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("FireFox")) {
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Browser Not support" + browser);
		}

	}

	// configure the browser setting such as implicity wait , maxmize browser and
	// navigate to the URL
	private void Confiurebrowser() {
		// Implicit wait
		int Implicitwait = Integer.parseInt(prop.getProperty("Implicit"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Implicitwait));

		// Maximize the browser
		driver.manage().window().maximize();

		// navigate to URL
		try {
			driver.get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to Navigate to the URL:" + e.getMessage());
		}

	}

	@AfterMethod
	public void teardown() {
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("Unbale to quit the driver:" + e.getMessage());
			}
		}

	}

	// Driver Getter Method

	public WebDriver getdriver() {
		return driver;
	}

	// driver setter method
	public void setdriver(WebDriver driver) {
		this.driver = driver;
	}

	// static wait for pause
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}
