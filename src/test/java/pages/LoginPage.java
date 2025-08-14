package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.Baseclass;

public class LoginPage extends Baseclass{
	WebElement login_nametxt;
	WebElement loginPasswordtxt;
	WebElement login_buttonName;
	
	public void enterUsername(String un) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		login_nametxt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loc.getProperty("login_username"))));
		login_nametxt.sendKeys(un);
	}
	
	public void enterpwd(String pwd) {
		loginPasswordtxt = driver.findElement(By.xpath(loc.getProperty("login_password")));
		loginPasswordtxt.sendKeys(pwd);
		
	}
	
	public void clickloginButton() {
		login_buttonName = driver.findElement(By.xpath(loc.getProperty("button_login")));
		login_buttonName.click();
		
	}
	
	

}
