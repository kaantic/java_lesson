package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PaymentPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    public String getCardNumberPlaceholder() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Номер карты']")
                )
        ).getAttribute("placeholder");
    }

    public String getCardDatePlaceholder() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[contains(@placeholder,'Срок')]")
                )
        ).getAttribute("placeholder");
    }

    public String getCvcPlaceholder() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='CVC']")
                )
        ).getAttribute("placeholder");
    }

    public String getCardHolderPlaceholder() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[contains(@placeholder,'Имя')]")
                )
        ).getAttribute("placeholder");
    }

    public boolean isVisaLogoDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//img[contains(@src,'visa')]")
                )
        ).isDisplayed();
    }

    public boolean isMastercardLogoDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//img[contains(@src,'mastercard')]")
                )
        ).isDisplayed();
    }

    public boolean isBelkartLogoDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//img[contains(@src,'belkart')]")
                )
        ).isDisplayed();
    }
}