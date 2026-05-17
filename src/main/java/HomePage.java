package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    // Закрытие cookie
    private void closeCookies() {
        try {
            WebElement cookieButton = driver.findElement(
                    By.xpath("//button[contains(text(),'Принять')]")
            );

            if (cookieButton.isDisplayed()) {
                cookieButton.click();
            }
        } catch (Exception ignored) {
        }

        try {
            WebElement cookieBlock = driver.findElement(
                    By.className("cookie")
            );

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].style.display='none';", cookieBlock);

        } catch (Exception ignored) {
        }
    }

    // Заголовок блока
    public String getOnlinePaymentTitle() {
        closeCookies();

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Онлайн')]")
                )
        );

        return title.getText();
    }
    // Услуги связи
    public void selectServicePayment() {
        closeCookies();

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[contains(text(),'Услуги связи')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }
    // Домашний интернет
    public void selectInternetPayment() {
        closeCookies();

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[contains(text(),'Домашний интернет')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }
    // Рассрочка
    public void selectInstallmentPayment() {
        closeCookies();

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[contains(text(),'Рассрочка')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }
    // Задолженность
    public void selectDebtPayment() {
        closeCookies();

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[contains(text(),'Задолженность')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }

    // Placeholder телефона
    public String getPhonePlaceholder() {
        WebElement phoneInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//input[@placeholder])[1]")
                )
        );

        return phoneInput.getAttribute("placeholder");
    }
    // Placeholder суммы
    public String getSumPlaceholder() {
        WebElement sumInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//input[@placeholder])[2]")
                )
        );

        return sumInput.getAttribute("placeholder");
    }

    // Ввод телефона
    public void fillPhone(String phone) {
        WebElement phoneInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@placeholder])[1]")
                )
        );

        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }
    // Ввод суммы
    public void fillSum(String sum) {
        WebElement sumInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@placeholder])[2]")
                )
        );

        sumInput.clear();
        sumInput.sendKeys(sum);
    }

    // Кнопка продолжить
    public void clickContinueButton() {
        WebElement continueButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(.,'Продолжить')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", continueButton);
    }
}