package com.example.back;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class LoginSeleniumTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    void testLoginAdminSuccess() {

        // 1. Vào trang login
        driver.get("http://localhost:5173/login");

        // 2. Chờ React render input email
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("email"))
        );
        emailInput.sendKeys("admin@foxystore.com");

        // 3. Nhập mật khẩu
        driver.findElement(By.name("password"))
                .sendKeys("123456");

        // 4. Click ĐĂNG NHẬP
        driver.findElement(By.xpath("//button[contains(text(),'ĐĂNG NHẬP')]"))
                .click();

        // 5. BẮT ALERT "Đăng nhập thành công"
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        Assertions.assertEquals("Đăng nhập thành công", alert.getText());
        alert.accept();

        // 6. Chờ redirect sang admin hoặc trang chủ
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/admin"),
                ExpectedConditions.urlToBe("http://localhost:5173/")
        ));

        // 7. Assert thành công
        String url = driver.getCurrentUrl();
        Assertions.assertTrue(
                url.contains("/admin") || url.equals("http://localhost:5173/"),
                " Không redirect đúng sau khi login admin"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
