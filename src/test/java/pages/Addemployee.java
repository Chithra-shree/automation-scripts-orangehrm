package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.Readxlsxdata;

public class Addemployee extends LoginPage {
	WebElement pimButtonName;
	WebElement addEmployeeButtonName;
	WebElement firstnamefield;
	WebElement lastnamefield;
	WebElement savebuttonName;
	WebElement employeeListName;

	//navigating to pim onhover and click on pim
	public void clickPim() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		pimButtonName = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loc.getProperty("pim_button"))));
		Actions action = new Actions(driver);
		action.moveToElement(pimButtonName).perform();
		pimButtonName.click();

	}

	//clicking on add employee button
	public void createEmployeeButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		addEmployeeButtonName = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loc.getProperty("addEmployee_button"))));
		addEmployeeButtonName.click();
	}

	//entering first name 
	public void enterFirstname(String fname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		firstnamefield = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loc.getProperty("emp_firstname"))));
		firstnamefield.sendKeys(fname);

	}

	//entering last name
	public void enterlastName(String lname) {
		lastnamefield = driver.findElement(By.xpath(loc.getProperty("emp_lastname")));
		lastnamefield.sendKeys(lname);

	}

	//clicking on save button of creating employee details
	public void clickSaveButton() {
		savebuttonName = driver.findElement(By.xpath(loc.getProperty("emp_saveButton")));
		savebuttonName.click();
	}

	//clicking on employee list tab
	public void employeeListClick() {
		employeeListName = driver.findElement(By.xpath(loc.getProperty("emp_listButton")));
		employeeListName.click();

	}

	//scrolling down for employee list
	public void employeeListScroll() throws InterruptedException {
		Thread.sleep(200);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement recordfound = driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span']"));
		js.executeScript("arguments[0].scrollIntoView(true)", recordfound);
	}

	//comparing the created employee names in the employee list
	public void compareEmployeeName() throws InterruptedException {
		List<WebElement> empnames = driver.findElements(By.xpath(loc.getProperty("emp_nameInEmpList")));
		System.out.println(Readxlsxdata.firstNames);
		Thread.sleep(300);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (WebElement names : empnames) {
			js.executeScript("arguments[0].scrollIntoView(true);", names);

			Thread.sleep(300);

			String searchEmpName = names.getText().trim().toLowerCase();

			if (Readxlsxdata.firstNames.contains(searchEmpName)) {
				System.out.println(searchEmpName + " is present in the employee list");

			}
		}

	}

}