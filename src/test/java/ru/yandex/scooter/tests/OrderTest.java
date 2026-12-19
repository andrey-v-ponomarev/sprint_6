package ru.yandex.scooter.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.scooter.pages.HomePage;
import ru.yandex.scooter.pages.OrderPage;
import ru.yandex.scooter.pages.RentPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для сценария заказа самоката")
public class OrderTest {
    private WebDriver driver;
    private HomePage homePage;
    private OrderPage orderPage;
    private RentPage rentPage;

    private static final String BASE_URL = "https://qa-scooter.education-services.ru/";
    private static final String FUTURE_DATE = "30.12.2026";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        homePage = new HomePage(driver);
        orderPage = new OrderPage(driver);
        rentPage = new RentPage(driver);
        homePage.navigateTo(BASE_URL);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @DisplayName("Позитивный сценарий заказа - кнопка 'Заказать' вверху - чёрный самокат")
    @CsvSource({
            "Иван,Петров,Москва ул. Тестовая 1,Комсомольская,79991234567,трое суток,black,Привезти с 10 до 12"
    })
    public void testOrderScenarioTopButtonBlackScooter(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String rentalPeriod,
            String color,
            String comment) {

        homePage.clickOrderButtonTop();
        assertTrue(orderPage.isPageDisplayed(),
                "Страница 'Для кого самокат' должна открыться");

        orderPage.fillOrderForm(firstName, lastName, address, metro, phone);
        orderPage.clickNextButton();

        assertTrue(rentPage.isPageDisplayed(),
                "Страница 'Про аренду' должна открыться");

        rentPage.fillRentForm(FUTURE_DATE, rentalPeriod, color, comment);
        rentPage.clickOrderButton();

        assertTrue(rentPage.isConfirmationModalDisplayed(),
                "Модальное окно подтверждения должно появиться");

        rentPage.confirmOrder();

        assertTrue(rentPage.isSuccessMessageDisplayed(),
                "Всплывающее окно с сообщением об успешном создании заказа должно появиться");

        String orderNumber = rentPage.getOrderNumber();
        assertFalse(orderNumber.isEmpty(),
                "Номер заказа должен быть получен");
    }

    @ParameterizedTest
    @DisplayName("Позитивный сценарий заказа - кнопка 'Заказать' вверху - серый самокат")
    @CsvSource({
            "Мария,Сидорова,Москва ул. Московская 50,Московские ворота,79995555555,семь суток,grey,Позвоните за 10 минут"
    })
    public void testOrderScenarioTopButtonGreyScooter(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String rentalPeriod,
            String color,
            String comment) {

        homePage.clickOrderButtonTop();
        assertTrue(orderPage.isPageDisplayed(),
                "Страница 'Для кого самокат' должна открыться");

        orderPage.fillOrderForm(firstName, lastName, address, metro, phone);
        orderPage.clickNextButton();

        assertTrue(rentPage.isPageDisplayed(),
                "Страница 'Про аренду' должна открыться");

        rentPage.fillRentForm(FUTURE_DATE, rentalPeriod, color, comment);
        rentPage.clickOrderButton();

        assertTrue(rentPage.isConfirmationModalDisplayed(),
                "Модальное окно подтверждения должно появиться");

        rentPage.confirmOrder();

        assertTrue(rentPage.isSuccessMessageDisplayed(),
                "Всплывающее окно с сообщением об успешном создании заказа должно появиться");

        String orderNumber = rentPage.getOrderNumber();
        assertFalse(orderNumber.isEmpty(),
                "Номер заказа должен быть получен");
    }

    @ParameterizedTest
    @DisplayName("Позитивный сценарий заказа - кнопка 'Заказать' внизу - чёрный самокат")
    @CsvSource({
            "Иван,Петров,Москва ул. Тестовая 1,Комсомольская,79991234567,трое суток,black,Привезти с 10 до 12"
    })
    public void testOrderScenarioBottomButtonBlackScooter(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String rentalPeriod,
            String color,
            String comment) {

        homePage.clickOrderButtonBottom();
        assertTrue(orderPage.isPageDisplayed(),
                "Страница 'Для кого самокат' должна открыться");

        orderPage.fillOrderForm(firstName, lastName, address, metro, phone);
        orderPage.clickNextButton();

        assertTrue(rentPage.isPageDisplayed(),
                "Страница 'Про аренду' должна открыться");

        rentPage.fillRentForm(FUTURE_DATE, rentalPeriod, color, comment);
        rentPage.clickOrderButton();

        assertTrue(rentPage.isConfirmationModalDisplayed(),
                "Модальное окно подтверждения должно появиться");

        rentPage.confirmOrder();

        assertTrue(rentPage.isSuccessMessageDisplayed(),
                "Всплывающее окно с сообщением об успешном создании заказа должно появиться");

        String orderNumber = rentPage.getOrderNumber();
        assertFalse(orderNumber.isEmpty(),
                "Номер заказа должен быть получен");
    }

    @ParameterizedTest
    @DisplayName("Позитивный сценарий заказа - кнопка 'Заказать' внизу - серый самокат")
    @CsvSource({
            "Мария,Сидорова,Москва ул. Московская 50,Московские ворота,79995555555,семь суток,grey,Позвоните за 10 минут"
    })
    public void testOrderScenarioBottomButtonGreyScooter(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String rentalPeriod,
            String color,
            String comment) {

        homePage.clickOrderButtonBottom();
        assertTrue(orderPage.isPageDisplayed(),
                "Страница 'Для кого самокат' должна открыться");

        orderPage.fillOrderForm(firstName, lastName, address, metro, phone);
        orderPage.clickNextButton();

        assertTrue(rentPage.isPageDisplayed(),
                "Страница 'Про аренду' должна открыться");

        rentPage.fillRentForm(FUTURE_DATE, rentalPeriod, color, comment);
        rentPage.clickOrderButton();

        assertTrue(rentPage.isConfirmationModalDisplayed(),
                "Модальное окно подтверждения должно появиться");

        rentPage.confirmOrder();

        assertTrue(rentPage.isSuccessMessageDisplayed(),
                "Всплывающее окно с сообщением об успешном создании заказа должно появиться");

        String orderNumber = rentPage.getOrderNumber();
        assertFalse(orderNumber.isEmpty(),
                "Номер заказа должен быть получен");
    }

    @ParameterizedTest
    @DisplayName("Проверка отмены заказа перед подтверждением")
    @CsvSource({
            "Иван,Петров,Москва ул. Тестовая 1,Комсомольская,79991234567,трое суток,black,Привезти с 10 до 12",
            "Мария,Сидорова,Москва ул. Московская 50,Московские ворота,79995555555,семь суток,grey,Позвоните за 10 минут"
    })
    public void testOrderCancellation(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String rentalPeriod,
            String color,
            String comment) {

        homePage.clickOrderButtonTop();
        assertTrue(orderPage.isPageDisplayed(),
                "Страница 'Для кого самокат' должна открыться");

        orderPage.fillOrderForm(firstName, lastName, address, metro, phone);
        orderPage.clickNextButton();

        assertTrue(rentPage.isPageDisplayed(),
                "Страница 'Про аренду' должна открыться");

        rentPage.fillRentForm(FUTURE_DATE, rentalPeriod, color, comment);
        rentPage.clickOrderButton();

        assertTrue(rentPage.isConfirmationModalDisplayed(),
                "Модальное окно подтверждения должно появиться");

        rentPage.cancelOrder();

        assertTrue(rentPage.isPageDisplayed(),
                "После отмены должны остаться на странице 'Про аренду'");
    }
}