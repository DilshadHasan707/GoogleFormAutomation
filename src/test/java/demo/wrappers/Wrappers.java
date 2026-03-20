package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void openUrl(ChromeDriver driver, String url) {
        driver.get(url);//"https://forms.gle/wjPkzeSEk1CM7KgGA"
    }

    public static void enterText(WebDriver driver, By locator, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void radioBtn(ChromeDriver driver, String radioBtnText) {
        try{
            String xpath = "//div[@role='radio']/../..//span[contains(text(),'6 - 10')]";
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            element.click();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void selectCheckBox(ChromeDriver driver, String value) {
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label = '" + value + "']")));
            element.click();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void selectDropdown(ChromeDriver driver, String dropdownText) {
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement listbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
            listbox.click();
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class, 'QXL7Te')]//span[text()='" +dropdownText +"']")));
            element.click();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void clickElement(ChromeDriver driver, WebElement element) {
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public static String getDateMinusDays(int days) {

        LocalDate currentDate = LocalDate.now();
        LocalDate minusDate = currentDate.minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String date = minusDate.format(formatter);
        return date;
        
    }

    public static String getEpochTimeAsString(){
        long epochTime = System.currentTimeMillis()/1000;
        String epochTimeString = String.valueOf(epochTime);
        return epochTimeString;
    }

    public static boolean alertHandle (ChromeDriver driver){
        boolean status = false;
        driver.switchTo().alert().dismiss();
        status = true;
        return status;
    }


}
