package org.ictkerala.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
WebDriver driver;
public LoginPage(WebDriver driver) {
	this.driver=driver;
}
public void signBtn() {
	WebElement btn=driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/header/div/div/div[1]/a"));
	btn.click();
}
public void loginPage(String email,String pass) {
	driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("pass");
	
}
public void lgnBtn() {
	WebElement lbtn=driver.findElement(By.xpath("//button[text()='Sign In']"));
	lbtn.click();

	
}
}