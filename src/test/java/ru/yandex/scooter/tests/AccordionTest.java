package ru.yandex.scooter.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.scooter.pages.HomePage;
import ru.yandex.scooter.utils.TestData;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для FAQ - выпадающий список 'Вопросы о важном'")
public class AccordionTest {
    private WebDriver driver;
    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            driver = new ChromeDriver(options);
            homePage = new HomePage(driver);
            homePage.navigateTo(TestData.BASE_URL);
            System.out.println("✓ Chrome запущен успешно");
        } catch (Exception e) {
            System.err.println("✗ Ошибка при инициализации WebDriver: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✓ WebDriver закрыт");
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    @DisplayName("Проверка открытия панелей FAQ по индексу")
    public void testAccordionPanelOpens(int index) throws InterruptedException {
        System.out.println("\n=== Тест аккордеона #" + index + " ===");

        homePage.clickAccordionButton(index);
        System.out.println("✓ Кнопка аккордеона нажата");
        Thread.sleep(300);

        String question = homePage.getAccordionButtonText(index);
        System.out.println("? Вопрос: " + question.substring(0, Math.min(50, question.length())) + "...");

        String panelText = homePage.getAccordionPanelText(index);
        assertFalse(panelText.isEmpty(),
                "Панель для вопроса '" + question + "' должна содержать текст");
        System.out.println("✓ Текст ответа найден");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    @DisplayName("Проверка, что все панели содержат текст ответов")
    public void testAllAccordionPanelsHaveContent(int index) throws InterruptedException {
        System.out.println("\n=== Проверка содержимого панели #" + index + " ===");

        homePage.clickAccordionButton(index);
        Thread.sleep(300);

        String panelText = homePage.getAccordionPanelText(index);
        assertTrue(!panelText.isEmpty() && panelText.length() > 0,
                "Панель с индексом " + index + " должна содержать текст ответа");
        System.out.println("✓ Панель содержит " + panelText.length() + " символов");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    @DisplayName("Проверка открытия нескольких панелей подряд")
    public void testMultipleAccordionPanelsOpen(int index) throws InterruptedException {
        System.out.println("\n=== Тест открытия нескольких панелей #" + index + " ===");

        homePage.clickAccordionButton(index);
        Thread.sleep(300);
        String firstPanelText = homePage.getAccordionPanelText(index);
        System.out.println("✓ Первая панель открыта");

        int nextIndex = (index + 1) % 8;
        homePage.clickAccordionButton(nextIndex);
        Thread.sleep(300);
        String secondPanelText = homePage.getAccordionPanelText(nextIndex);
        System.out.println("✓ Вторая панель открыта");

        assertFalse(firstPanelText.isEmpty(), "Первая панель должна содержать текст");
        assertFalse(secondPanelText.isEmpty(), "Вторая панель должна содержать текст");
        System.out.println("✓ Обе панели содержат текст");
    }
}