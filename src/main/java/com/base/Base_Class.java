package com.base;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;







public abstract class Base_Class {

	public static WebDriver driver;
	public static WebDriverWait wait;

	protected static WebDriver launchBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			driver.manage().window().maximize();
			 System.out.println("BROWSER LAUNCH ");
			} catch (Exception e) {
			e.printStackTrace();
			}
		return driver;
	}

	protected static void launchUrl(String urlLink) {
		try {
			driver.get(urlLink);
			 System.out.println("URL LAUNCH ");
			} catch (Exception e) {
			e.printStackTrace();
			}
	}

	protected static void elementClick(WebElement element) {
		try {
			element.click();
			} catch (Exception e) {
			e.printStackTrace();
			}
	}

	protected static void passInput(WebElement element, String value) {
		try {
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.clear();
			element.sendKeys(value);
			
		} catch (Exception e) {
			e.printStackTrace();
				}
	}
	
	protected static void takeScreenshot(String filename)
	{
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			String timestamp = String.valueOf(System.currentTimeMillis());
			File destination = new File("E:\\java app and library\\Maven_Project\\screenshot\\demoblaze/"+filename+ "-"+ timestamp + ".png");
			FileHandler.copy(source,destination);
			System.out.println("SCREENSHOT DONE");
    	
		} catch (Exception e) {
			e.printStackTrace();
				}
	}
	
	protected static void clickOnElement(WebElement element) {
		try {
			driver.navigate().refresh();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
			} catch (Exception e) {
			e.printStackTrace();
			}
	}
	
	protected static void getAlert() {
		
		try {
            
            WebDriverWait alertWait = (wait != null) ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = alertWait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            System.out.println("ALERT: " + alertText);
            alert.accept();
            } catch (Exception e) {
            System.out.println("Error handling alert: " + e.getMessage());
            e.printStackTrace();
        }
		}
	
	protected static void clickOnElements(WebElement element) {
		try {
			driver.navigate().refresh();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
			} catch (Exception e) {
			e.printStackTrace();
			}
	}
	
		
	protected static String getText(WebElement element) {
        try {
            WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            localWait.until(ExpectedConditions.visibilityOf(element));
            String text = element.getText();
            System.out.println("Element text: " + text);
            return text;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
	
	protected static void scrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println("Scrolled to element");
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}