package ru.yandex.scooter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateTo(String url) {
        driver.get(url);
        // Закрываем cookie согласие если оно есть
        closeCookieConsent();
    }

    private void closeCookieConsent() {
        try {
            WebElement cookieButton = wait.until(
                    ExpectedConditions.elementToBeClickable(HomePageLocators.COOKIE_CONFIRM_BUTTON)
            );
            cookieButton.click();
            System.out.println("✓ Cookie согласие закрыто");
        } catch (Exception e) {
            System.out.println("ℹ Cookie согласие не найдено или уже закрыто");
        }
    }

    public void clickOrderButtonTop() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(HomePageLocators.ORDER_BUTTON_TOP)
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        button.click();
    }

    public void clickOrderButtonBottom() {
        // Закрываем cookie если они есть
        try {
            WebElement cookieConsent = driver.findElement(HomePageLocators.COOKIE_CONSENT);
            if (cookieConsent.isDisplayed()) {
                WebElement cookieButton = driver.findElement(HomePageLocators.COOKIE_CONFIRM_BUTTON);
                cookieButton.click();
                Thread.sleep(500);
            }
        } catch (Exception e) {
            // Cookie уже закрыты
        }

        WebElement button = driver.findElement(HomePageLocators.ORDER_BUTTON_BOTTOM);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        wait.until(ExpectedConditions.elementToBeClickable(HomePageLocators.ORDER_BUTTON_BOTTOM)).click();
    }

    public void clickAccordionButton(int index) {

        try {
            closeCookieConsent();
        } catch (Exception e) {

        }

        List<WebElement> buttons = driver.findElements(HomePageLocators.ACCORDION_BUTTONS);
        WebElement button = buttons.get(index);

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }

    public String getAccordionPanelText(int index) {
        List<WebElement> panels = driver.findElements(HomePageLocators.ACCORDION_PANELS);
        return panels.get(index).getText();
    }

    public String getAccordionButtonText(int index) {
        List<WebElement> buttons = driver.findElements(HomePageLocators.ACCORDION_BUTTONS);
        return buttons.get(index).getText();
    }

    public boolean isFAQVisible() {
        return driver.findElement(HomePageLocators.FAQ_SECTION).isDisplayed();
    }

    public boolean isHowItWorksVisible() {
        return driver.findElement(HomePageLocators.HOW_IT_WORKS_SECTION).isDisplayed();
    }
}