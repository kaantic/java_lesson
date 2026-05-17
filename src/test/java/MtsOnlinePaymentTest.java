package tests;

import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.PaymentPage;

import static org.junit.jupiter.api.Assertions.*;

public class MtsOnlinePaymentTest extends BaseTest {

    private static final String PHONE = "297777777";
    private static final String SUM = "5";

    @Test
    public void testOnlinePaymentBlock() {

        HomePage homePage = new HomePage(driver);

        assertTrue(
                homePage.getOnlinePaymentTitle()
                        .contains("Онлайн пополнение")
        );
    }

    @Test
    public void testPlaceholdersForServicePayment() {

        HomePage homePage = new HomePage(driver);

        homePage.selectServicePayment();

        assertEquals(
                "Номер телефона",
                homePage.getPhonePlaceholder()
        );

        assertEquals(
                "Сумма",
                homePage.getSumPlaceholder()
        );
    }

    @Test
    public void testPlaceholdersForInternetPayment() {

        HomePage homePage = new HomePage(driver);

        homePage.selectInternetPayment();

        assertEquals(
                "Номер абонента",
                homePage.getPhonePlaceholder()
        );

        assertEquals(
                "Сумма",
                homePage.getSumPlaceholder()
        );
    }

    @Test
    public void testPlaceholdersForInstallmentPayment() {

        HomePage homePage = new HomePage(driver);

        homePage.selectInstallmentPayment();

        assertEquals(
                "Номер счета на 44",
                homePage.getPhonePlaceholder()
        );

        assertEquals(
                "Сумма",
                homePage.getSumPlaceholder()
        );
    }

    @Test
    public void testPlaceholdersForDebtPayment() {

        HomePage homePage = new HomePage(driver);

        homePage.selectDebtPayment();

        assertEquals(
                "Номер счета на 2073",
                homePage.getPhonePlaceholder()
        );

        assertEquals(
                "Сумма",
                homePage.getSumPlaceholder()
        );
    }

    @Test
    public void testServicePaymentModal() {

        HomePage homePage = new HomePage(driver);

        homePage.selectServicePayment();

        homePage.fillPhone(PHONE);

        homePage.fillSum(SUM);

        homePage.clickContinueButton();

        PaymentPage paymentPage = new PaymentPage(driver);

        assertEquals(
                "Номер карты",
                paymentPage.getCardNumberPlaceholder()
        );

        assertEquals(
                "MM/YY",
                paymentPage.getCardDatePlaceholder()
        );

        assertEquals(
                "CVC",
                paymentPage.getCvcPlaceholder()
        );

        assertEquals(
                "Имя держателя (как на карте)",
                paymentPage.getCardHolderPlaceholder()
        );

        assertTrue(paymentPage.isVisaLogoDisplayed());

        assertTrue(paymentPage.isMastercardLogoDisplayed());

        assertTrue(paymentPage.isBelkartLogoDisplayed());
    }
}