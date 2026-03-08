package FlightBooking;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AppTest {
    WebDriver driver;
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("Before suite is running");
    }

    @BeforeTest
    @Parameters("browser")
    public void beforeTest(String browser) throws InterruptedException {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver();
        driver.get("https://demo.opencart.com/");
        Thread.sleep(1000);
            System.out.println("Chrome browser launched");
        } else if (browser.equalsIgnoreCase("firefox")) {
            System.out.println("firefox browser is launched");
        }
    }


    @BeforeClass
    public void beforeClass() {
        System.out.println("Before class is running");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Before method is running");
    }

    @Test
    public void test1(){
        System.out.println("Test is running");
    }
    @AfterMethod
    public void AfterMethod(){
        System.out.println("After method is running");
    }

    @AfterClass
    public void AfterClass(){
        System.out.println("After class is running");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("After test is running");
    }

    @AfterSuite
    public void afterSuite(){
        System.out.println("After suite is running");
    }
}