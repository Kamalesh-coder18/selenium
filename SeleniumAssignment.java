import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SeleniumAssignment {

    private WebDriver driver;
    private WebDriverWait wait;

    private String username;
    private String accessKey;

   
    @Parameters({
        "browser",
        "browserVersion",
        "platformName"
    })
    @BeforeMethod
    public void setUp(
            String browser,
            String browserVersion,
            String platformName) throws MalformedURLException {

        username = System.getenv("LT_USERNAME");
        accessKey = System.getenv("LT_ACCESS_KEY");

        if (username == null || username.trim().isEmpty()) {
            throw new RuntimeException("LT_USERNAME is not set.");
        }

        if (accessKey == null || accessKey.trim().isEmpty()) {
            throw new RuntimeException("LT_ACCESS_KEY is not set.");
        }

        Map<String, Object> ltOptions = new HashMap<>();

        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);

        ltOptions.put("platformName", platformName);

        ltOptions.put("project", "Selenium 101");
        ltOptions.put("build", "Selenium 101 Assignment");

        ltOptions.put(
                "name",
                "Selenium Assignment - " + browser
        );

        ltOptions.put("video", true);
        ltOptions.put("visual", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        ltOptions.put("w3c", true);

      

        if (browser.equalsIgnoreCase("firefox")) {

            FirefoxOptions options = new FirefoxOptions();

            options.setBrowserVersion(browserVersion);
            options.setPlatformName(platformName);

            options.setCapability(
                    "LT:Options",
                    ltOptions
            );

            driver = new RemoteWebDriver(
                    new URL("https://hub.lambdatest.com/wd/hub"),
                    options
            );

        } else {

            ChromeOptions options = new ChromeOptions();

            options.setBrowserVersion(browserVersion);
            options.setPlatformName(platformName);

            options.setCapability(
                    "LT:Options",
                    ltOptions
            );

            driver = new RemoteWebDriver(
                    new URL("https://hub.lambdatest.com/wd/hub"),
                    options
            );
        }

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        driver.manage().window().maximize();
    }

    @Test
    public void simpleFormDemoTest() {

        driver.get(
                "https://www.lambdatest.com/selenium-playground"
        );

        WebElement simpleForm =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.linkText("Simple Form Demo")
                        )
                );

        simpleForm.click();

        wait.until(
                ExpectedConditions.urlContains(
                        "simple-form-demo"
                )
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains(
                        "simple-form-demo"
                ),
                "URL does not contain simple-form-demo"
        );

        String message = "Welcome to LambdaTest";

        WebElement messageBox =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("user-message")
                        )
                );

        messageBox.clear();
        messageBox.sendKeys(message);

        WebElement showInput =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.id("showInput")
                        )
                );

        showInput.click();

        WebElement result =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("message")
                        )
                );

        Assert.assertEquals(
                result.getText(),
                message,
                "Message displayed is incorrect"
        );
    }

  
    @Test
    public void dragDropSliderTest() {

        driver.get(
                "https://www.lambdatest.com/selenium-playground"
        );

        WebElement sliderDemo =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.linkText("Drag & Drop Sliders")
                        )
                );

        sliderDemo.click();

        wait.until(
                ExpectedConditions.urlContains(
                        "drag-drop-range-sliders-demo"
                )
        );

        // Find the required slider
        WebElement slider =
                wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                By.cssSelector("#slider1 input.sp__range")
                        )
                );

        // Scroll slider into view
        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                slider
        );


        wait.until(
                ExpectedConditions.elementToBeClickable(slider)
        );

        slider.click();

        // Move to maximum value
        slider.sendKeys(Keys.END);

        // 100 -> 99 -> 98 -> 97 -> 96 -> 95
        for (int i = 0; i < 5; i++) {
            slider.sendKeys(Keys.ARROW_LEFT);
        }

        // Get displayed range
        WebElement range =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("range")
                        )
                );

        // Wait until displayed value becomes 95
        wait.until(
                ExpectedConditions.textToBe(
                        By.id("range"),
                        "95"
                )
        );

        Assert.assertEquals(
                range.getText().trim(),
                "95",
                "Slider value is not 95"
        );
    }

   

    @Test
    public void inputFormSubmitTest() {

        driver.get(
                "https://www.lambdatest.com/selenium-playground"
        );

        WebElement inputForm =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.linkText("Input Form Submit")
                        )
                );

        inputForm.click();

        wait.until(
                ExpectedConditions.urlContains(
                        "input-form-demo"
                )
        );

      
        WebElement name =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("name")
                        )
                );

        name.clear();
        name.sendKeys("Jeyasurya");

        

        WebElement email =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputEmail4")
                        )
                );

        email.clear();
        email.sendKeys("suryajjs1708@gmail.com");

       

        WebElement password =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputPassword4")
                        )
                );

        password.clear();
        password.sendKeys("Password123");

        

        WebElement company =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("company")
                        )
                );

        company.clear();
        company.sendKeys("LambdaTest");

       

        WebElement website =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("websitename")
                        )
                );

        website.clear();
        website.sendKeys(
                "https://www.lambdatest.com"
        );

      
        WebElement country =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.name("country")
                        )
                );

        Select selectCountry =
                new Select(country);

        selectCountry.selectByVisibleText(
                "United States"
        );

       
        WebElement city =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputCity")
                        )
                );

        city.clear();
        city.sendKeys("San Jose");

      

        WebElement address1 =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputAddress1")
                        )
                );

        address1.clear();
        address1.sendKeys(
                "Googleplex, 1600 Amphitheatre Pkwy"
        );

       

        WebElement address2 =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputAddress2")
                        )
                );

        address2.clear();
        address2.sendKeys(
                "Mountain View, CA 94043"
        );

       

        WebElement state =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputState")
                        )
                );

        state.clear();
        state.sendKeys("California");

      

        WebElement zip =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("inputZip")
                        )
                );

        zip.clear();
        zip.sendKeys("94088");


        WebElement submitButton =
                wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                By.cssSelector(
                                        "#seleniumform button[type='submit']"
                                )
                        )
                );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        // Scroll button to center
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'center'});",
                submitButton
        );

        // Give browser time to finish layout/animation
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

      

        js.executeScript(
                "arguments[0].click();",
                submitButton
        );

       

        WebElement successMessage =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.cssSelector(".success-msg")
                        )
                );

        wait.until(
                ExpectedConditions.textToBePresentInElement(
                        successMessage,
                        "Thanks for contacting us"
                )
        );

        Assert.assertTrue(
                successMessage.getText().contains(
                        "Thanks for contacting us"
                ),
                "Success message was not displayed"
        );
    }

    

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}

























