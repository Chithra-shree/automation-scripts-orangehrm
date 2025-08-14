package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	public WebDriver driver;
	public Properties testdata = new Properties();
	public Properties loc = new Properties();

	@BeforeClass
	public void launchbrowser() throws IOException {
		if (driver == null) {
			try (FileReader fir = new FileReader(System.getProperty("user.dir")
					+ "\\src\\test\\resources\\configuration_files\\locators.properties");
					FileReader fir1 = new FileReader(System.getProperty("user.dir")
							+ "\\src\\test\\resources\\configuration_files\\testdata.properties")) {

				loc.load(fir);
				testdata.load(fir1);

			} catch (IOException e) {
				System.err.println("Error loading property files" + e.getMessage());
				throw e;
			}

			System.out.println("Browser: " + testdata.getProperty("browser"));
			System.out.println("domain: " + testdata.getProperty("url"));

			if ("chrome".equalsIgnoreCase(testdata.getProperty("browser"))) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if ("firefox".equalsIgnoreCase(testdata.getProperty("browser"))) {
				WebDriverManager.firefoxdriver().browserVersion("latest").setup();
				driver = new FirefoxDriver();
			}

			if (driver != null) {
				driver.get(testdata.getProperty("url"));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();

			} else {
				System.err.println("Driver initialization failed");
			}
		}
	}

	@AfterClass
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}
}
