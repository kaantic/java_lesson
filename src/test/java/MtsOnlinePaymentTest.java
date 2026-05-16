import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class MtsOnlinePaymentTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String BASE_URL = "https://www.mts.by";
    private static final String PHONE_NUMBER = "297777777";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(BASE_URL);
    }
    private void acceptCookiesIfPresent() {
        try {
            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[6]/main/div/div[2]/div/div[2]/button[3]")
            ));
            acceptButton.click();
            System.out.println("Окно с куки было закрыто.");
            wait.until(ExpectedConditions.stalenessOf(acceptButton));
        } catch (TimeoutException e) {
            System.out.println("Окно с куки не появилось, продолжаем.");
        }
    }

    @Test
    public void testOnlinePaymentBlock() {
        acceptCookiesIfPresent();
        WebElement blockTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Онлайн')]")
        ));
        assertTrue(blockTitle.getText().contains("Онлайн пополнение"),
                "Название блока не соответствует ожидаемому");

        String[] paymentLogos = {"visa", "mastercard", "belkart"};
        for (String logo : paymentLogos) {
            WebElement logoElement = driver.findElement(
                    By.xpath("//img[contains(@src, '" + logo + "')]")
            );
            assertTrue(logoElement.isDisplayed(),
                    "Логотип платежной системы " + logo.toUpperCase() + " не отображается");
        }

        WebElement detailsLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Подробнее о сервисе")
        ));
        detailsLink.click();

        wait.until(ExpectedConditions.urlContains("help"));

        assertTrue(driver.getCurrentUrl().contains("help"),
                "URL после перехода не содержит 'help': " + driver.getCurrentUrl());

        driver.navigate().back(); // возврат на главную
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[.//img[@alt='МТС']]")
        ));

        wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Онлайн пополнение')]")));

        WebElement serviceDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("payment-type-select")
        ));

        serviceDropdown.click();
        WebElement connectionService = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Услуги связи')]")
        ));
        connectionService.click();

        WebElement phoneField = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("connection-phone")
        ));
        phoneField.click();
        phoneField.clear();
        phoneField.sendKeys(PHONE_NUMBER);

        WebElement sumField = driver.findElement(By.id("connection-sum"));
        sumField.click();
        sumField.clear();
        sumField.sendKeys("5");

        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Продолжить')]")
        ));
        continueButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("payment-form")
        ));
        assertTrue(driver.getCurrentUrl().contains("payment"),
                "Переход на страницу оплаты не выполнен");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}