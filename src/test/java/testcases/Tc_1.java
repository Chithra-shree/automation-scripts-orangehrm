package testcases;

import org.testng.annotations.Test;

import pages.Addemployee;
import utilities.Readxlsxdata;

public class Tc_1 extends Addemployee {

	@Test
	public void login() throws InterruptedException {

		enterUsername("Admin");
		enterpwd("admin123");
		clickloginButton();
	}

	@Test(dependsOnMethods = {
			"login" }, dataProviderClass = Readxlsxdata.class, dataProvider = "creationOfEmployeeDetails")
	public void employee_details(String firstname, String lastname) {
		clickPim();

		createEmployeeButton();
		enterFirstname(firstname);
		enterlastName(lastname);
		clickSaveButton();
		employeeListClick();

	}

	@Test(dependsOnMethods = { "employee_details" })
	public void checkEmpExists() throws InterruptedException {
		employeeListScroll();
		compareEmployeeName();
	}

}
