package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01() throws InterruptedException {

        //url
        Wrappers.openUrl(driver, "https://forms.gle/wjPkzeSEk1CM7KgGA");

        Thread.sleep(2000);
        System.out.println("Google Form Opened Successfully!");

        //name
        By nameField = By.xpath("(//input[@type='text'])[1]");
        Wrappers.enterText(driver, nameField, "Crio Learner");

        //answer
        String epoch = Wrappers.getEpochTimeAsString();
        String text = "I want to be the best QA Engineer! " + epoch;

        By textArea = By.xpath("//textarea");
        Wrappers.enterText(driver, textArea, text);

        //radio
        Wrappers.radioBtn(driver, "6 - 10");

        Thread.sleep(1000);

        //checkboxe
        Wrappers.selectCheckBox(driver, "Java");
        Wrappers.selectCheckBox(driver, "Selenium");
        Wrappers.selectCheckBox(driver, "TestNG");

        //dropdown
        Wrappers.selectDropdown(driver, "Mr");

        Thread.sleep(1000);

        //date
        String date = Wrappers.getDateMinusDays(7);
        By dateField = By.xpath("//input[@type='date']");
        Wrappers.enterText(driver, dateField, date);

        //time
        By hour = By.xpath("//input[@aria-label='Hour']");
        By minute = By.xpath("//input[@aria-label='Minute']");

        Wrappers.enterText(driver, hour, "07");
        Wrappers.enterText(driver, minute, "30");
        
        System.out.println("Filled all details");

        //submit
        By submitBtn = By.xpath("//span[text()='Submit']");
        Wrappers.clickElement(driver, driver.findElement(submitBtn));

        Thread.sleep(2000);


        //success msg
        By successMsg = By.xpath("//div[contains(text(),'response')]");
        String message = driver.findElement(successMsg).getText();

        System.out.println("Form Submitted Successfully: " + message);

        System.out.println("Test Case 1 Passed!");
    }
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}