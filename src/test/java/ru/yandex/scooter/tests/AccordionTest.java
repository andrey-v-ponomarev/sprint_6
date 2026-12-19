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

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для FAQ - выпадающий список 'Вопросы о важном'")
public class AccordionTest {
    private WebDriver driver;
    private HomePage homePage;

    private static final String BASE_URL = "https://qa-scooter.education-services.ru/";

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
        homePage.navigateTo(BASE_URL);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @DisplayName("Когда нажимаешь на стрелочку вопроса, открывается соответствующий текст ответа")
    @CsvSource({
            "0, Сколько это стоит, Сутки — 400 рублей",
            "1, Хочу сразу несколько самокатов, один заказ — один самокат",
            "2, Как рассчитывается время аренды, Допустим, вы оформляете заказ на 8 мая",
            "3, Можно ли заказать самокат прямо, Только начиная с завтрашнего дня",
            "4, Можно ли продлить заказ, Пока что нет",
            "5, Вы привозите зарядку вместе, Самокат приезжает к вам с полной зарядкой",
            "6, Можно ли отменить заказ, Да, пока самокат не привезли",
            "7, Я жизу за МКАДом, Да, обязательно"
    })
    public void testAccordionOpensCorrectAnswer(int index, String questionKeyword, String answerKeyword) {
        // Проверяем что вопрос отображается
        String questionText = homePage.getAccordionButtonText(index);
        assertTrue(questionText.contains(questionKeyword),
                "Вопрос с индексом " + index + " должен содержать: '" + questionKeyword + "'");

        // Нажимаем на стрелочку (кнопку вопроса)
        homePage.clickAccordionButton(index);

        // Проверяем что открывается соответствующий текст ответа
        String panelText = homePage.getAccordionPanelText(index);
        assertTrue(panelText.contains(answerKeyword),
                "После клика на вопрос " + index + " должен открыться ответ содержащий: '" + answerKeyword + "', получен: '" + panelText + "'");
    }
}