package base;

import org.testng.annotations.Test;

import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest{

	LoginPage loginPage;
	@Test
	public void loginTest() throws Exception {
		loginPage = new LoginPage(driver);

	// Read data from Excel
	String username = ExcelUtils.getCellData(1, 0);
	String password = ExcelUtils.getCellData(1, 1);
	//String username1 = ExcelUtils.getCellData(1, 1);
	//String password1 = ExcelUtils.getCellData(2, 2);
	
	
	 loginPage. login(username, password);
	ExcelUtils.setCellData(1, 2, "Login Attempted");
	 //loginPage. login(username1, password1);
	//ExcelUtils.setCellData(1, 2, "Login Attempted");

}
}
