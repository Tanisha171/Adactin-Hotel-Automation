package testng;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class TestNG2 {
	static WebDriver driver;
	
	@BeforeClass
	public void browserLaunch() {
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 }
	@Test(priority = 1)
	public void userName() {
	    String username = "Tanisha25";
	    driver.findElement(By.id("username")).sendKeys(username);
	    System.out.println("Entered Username: " + username);
	}

	@Test(priority = 2)
	public void password() {
	    String password = "VXZIX6";
	    driver.findElement(By.id("password")).sendKeys(password);
	    System.out.println("Entered Password: " + password);
	}

	@Test(priority = 3)
	public void button() {
	    driver.findElement(By.id("login")).click();
	}

	
	@Test(priority = 4)
	public void switchToChildWindow() {
	    Set<String> windowHandles = driver.getWindowHandles();
	    List<String> windows = new ArrayList<>(windowHandles);
	    driver.switchTo().window(windows.get(0));
	}

	@Test(priority = 5)
	public void location() {
	    WebElement a = driver.findElement(By.id("location"));
	    Select s = new Select(a);
	    s.selectByIndex(5);
	    System.out.println("Selected Location index: 5");
	}

	@Test(priority = 6)
	public void hotels() {
	    WebElement a = driver.findElement(By.id("hotels"));
	    Select s1 = new Select(a);
	    s1.selectByIndex(2);
	    System.out.println("Selected Hotel index: 2");
	}

	@Test(priority = 7)
	public void roomtype() {
	    WebElement a = driver.findElement(By.id("room_type"));
	    Select s2 = new Select(a);
	    s2.selectByIndex(3);
	    System.out.println("Selected Room Type index: 3");
	}

	@Test(priority = 8)
	public void noofrooms() {
	    WebElement a = driver.findElement(By.id("room_nos"));
	    Select s3 = new Select(a);
	    s3.selectByIndex(5);
	    System.out.println("Selected No. of Rooms index: 5");
	}

	@Test(priority = 9)
	public void checkindate() {
	    String checkIn = "10/08/2025";
	    driver.findElement(By.id("datepick_in")).sendKeys(checkIn);
	    System.out.println("Entered Check-in Date: " + checkIn);
	}

	@Test(priority = 10)
	public void checkoutdate() {
	    String checkOut = "29/08/2025";
	    driver.findElement(By.id("datepick_out")).sendKeys(checkOut);
	    System.out.println("Entered Check-out Date: " + checkOut);
	}

	@Test(priority = 11)
	public void adults() {
	    WebElement a = driver.findElement(By.id("adult_room"));
	    Select s4 = new Select(a);
	    s4.selectByIndex(2);
	    System.out.println("Selected Adults index: 2");
	}

	@Test(priority = 12)
	public void child() {
	    WebElement a = driver.findElement(By.id("child_room"));
	    Select s5 = new Select(a);
	    s5.selectByIndex(0);
	    System.out.println("Selected Child index: 0");
	}

	@Test(priority = 13)
	public void Search() {
	    driver.findElement(By.id("Submit")).click();
	}

	@Test(priority = 14)
	public void switchToChildWindow2() {
	    Set<String> windowHandles = driver.getWindowHandles();
	    List<String> windows = new ArrayList<>(windowHandles);
	    driver.switchTo().window(windows.get(0));
	}

	@Test(priority = 15)
	public void radiobtn() {
	    driver.findElement(By.id("radiobutton_0")).click();
	    System.out.println("Clicked Radio Button");
	}

	@Test(priority = 16)
	public void Continue() {
	    driver.findElement(By.id("continue")).click();
	}

	
	@Test(priority = 17)
	public void switchToChildWindow3() {
	    Set<String> windowHandles = driver.getWindowHandles();
	    List<String> windows = new ArrayList<>(windowHandles);
	    driver.switchTo().window(windows.get(0));
	}

	@Test(priority = 18)
	public void FirName() {
	    String firstName = "Tanisha";
	    driver.findElement(By.id("first_name")).sendKeys(firstName);
	    System.out.println("Entered First Name: " + firstName);
	}

	@Test(priority = 19)
	public void LasName() {
	    String lastName = "Sawant";
	    driver.findElement(By.id("last_name")).sendKeys(lastName);
	    System.out.println("Entered Last Name: " + lastName);
	}

	@Test(priority = 20)
	public void Add() {
	    String address = "Maharashtra";
	    driver.findElement(By.id("address")).sendKeys(address);
	    System.out.println("Entered Address: " + address);
	}

	@Test(priority = 21)
	public void CardNo() {
	    String cardNumber = "1234567898765432562";
	    driver.findElement(By.id("cc_num")).sendKeys(cardNumber);
	    System.out.println("Entered Card Number: " + cardNumber);
	}

	@Test(priority = 22)
	public void CardType() {
	    WebElement a = driver.findElement(By.id("cc_type"));
	    Select s6 = new Select(a);
	    s6.selectByIndex(2);
	    System.out.println("Selected Card Type index: 2");
	}

	@Test(priority = 23)
	public void Exp1() {
	    WebElement a = driver.findElement(By.id("cc_exp_month"));
	    Select s7 = new Select(a);
	    s7.selectByIndex(4);
	    System.out.println("Selected Expiry Month index: 4");
	}

	@Test(priority = 24)
	public void Exp2() {
	    WebElement a = driver.findElement(By.id("cc_exp_year"));
	    Select s8 = new Select(a);
	    s8.selectByIndex(5);
	    System.out.println("Selected Expiry Year index: 5");
	}

	@Test(priority = 25)
	public void CVVNo() {
	    String cvv = "369";
	    driver.findElement(By.id("cc_cvv")).sendKeys(cvv);
	    System.out.println("Entered CVV: " + cvv);
	}

	@Test(priority = 26)
	public void Bknow() {
	    driver.findElement(By.id("book_now")).click();
	}
	
	@Test(priority = 27)
	public void switchToChildWindow4() {
	    Set<String> windowHandles = driver.getWindowHandles();
	    List<String> windows = new ArrayList<>(windowHandles);
	    driver.switchTo().window(windows.get(0));
	}
	
	@Test(priority = 28)
	public void OrderID() throws InterruptedException {

		WebElement order = driver.findElement(By.id("order_no"));
		String text = order.getAttribute("value");
		System.out.println("Order ID: " + text);
	}
	
	@Test(priority = 29)
	public void switchToChildWindow5() {
	    Set<String> windowHandles = driver.getWindowHandles();
	    List<String> windows = new ArrayList<>(windowHandles);
	    driver.switchTo().window(windows.get(0));
	}
	
	@Test(priority = 30)
	public void Itinerary() {
		driver.findElement(By.id("my_itinerary")).click();
	}

}

