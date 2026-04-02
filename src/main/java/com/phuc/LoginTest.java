package com.phuc;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LoginTest {
    WebDriver driver;
    WebDriverWait wait;
    private static List<String> summaryTable = new ArrayList<>();

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://ktx-frontend-indol.vercel.app/login");
    }

    @Test
    public void TC_01_LoginSuccess() {
        System.out.println(">>> Đang chạy: TC_01");
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("admin");
            driver.findElement(By.id("password")).sendKeys("123456");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Đợi chuyển hướng thành công
            wait.until(ExpectedConditions.urlContains("/admin"));
            summaryTable.add("ID: TC_01 | Status: PASS | Actual: Vào trang chủ thành công");
        } catch (Exception e) {
            summaryTable.add("ID: TC_01 | Status: FAIL | Error: Lỗi đăng nhập");
        }
    }

    @Test
    public void TC_02_LoginWrongInfo() {
        System.out.println(">>> Đang chạy: TC_02");
        try {
            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("admin");
            driver.findElement(By.id("password")).sendKeys("sai_pass");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Bắt thông báo lỗi popup (Ant Design message)
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'ant-message')]//span[contains(text(), 'Sai')]")));
            summaryTable.add("ID: TC_02 | Status: PASS | Actual: " + errorMsg.getText());
        } catch (Exception e) {
            summaryTable.add("ID: TC_02 | Status: FAIL | Error: Không thấy message báo sai");
        }
    }

    @Test
    public void TC_03_EmptyUsername() {
        System.out.println(">>> Đang chạy: TC_03");
        try {
            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("123456");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Bắt lỗi validation của field (thường nằm trong div role alert)
            WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@role='alert' and contains(text(), 'mã quân hàm')]")));
            summaryTable.add("ID: TC_03 | Status: PASS | Actual: " + alert.getText());
        } catch (Exception e) {
            summaryTable.add("ID: TC_03 | Status: FAIL | Error: Không thấy báo trống mã quân hàm");
        }
    }

    @Test
    public void TC_04_EmptyPassword() {
        System.out.println(">>> Đang chạy: TC_04");
        try {
            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("admin");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@role='alert' and contains(text(), 'mật khẩu')]")));
            summaryTable.add("ID: TC_04 | Status: PASS | Actual: " + alert.getText());
        } catch (Exception e) {
            summaryTable.add("ID: TC_04 | Status: FAIL | Error: Không thấy báo trống mật khẩu");
        }
    }

    @After
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }

    public static void main(String[] args) {
        System.out.println("--- BẮT ĐẦU CHẠY KIỂM THỬ ---");
        JUnitCore.runClasses(LoginTest.class);

        System.out.println("\n====================================================");
        System.out.println("            BẢNG TỔNG KẾT KẾT QUẢ TEST              ");
        System.out.println("====================================================");
        // In theo thứ tự ID để khớp với Excel
        summaryTable.stream().sorted().forEach(System.out::println);
        System.out.println("====================================================");
    }
}