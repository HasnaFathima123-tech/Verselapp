package org.ictkerala.testcases;

import org.ictkerala.base.TestBase;
import org.ictkerala.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class LoginTest extends TestBase {
WebDriver driver;
LoginPage lbj;
@BeforeClass
public void ojinit() {
	lbj=new LoginPage(driver);
}
public void tc001_login() {
	lbj.signBtn();
	lbj.loginPage("surya@gmail.com", "surya123");
	lbj.lgnBtn();
}
}
