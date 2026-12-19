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
        closeCookieConsent();
    }

    private void closeCookieConsent() {
        try {
            WebElement cookieButton = wait.until(
                    ExpectedConditions.elementToBeClickable(HomePageLocators.COOKIE_CONFIRM_BUTTON)
            );
            cookieButton.click();
        } catch (Exception e) {
            // Cookie согласие не найдено или уже закрыто - это нормально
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
        closeCookieConsent();

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(HomePageLocators.ORDER_BUTTON_BOTTOM)
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        button.click();
    }

    public void clickAccordionButton(int index) {
        closeCookieConsent();

        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(HomePageLocators.ACCORDION_BUTTONS)
        );
        WebElement button = buttons.get(index);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }

    public String getAccordionPanelText(int index) {
        List<WebElement> panels = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(HomePageLocators.ACCORDION_PANELS)
        );
        return panels.get(index).getText();
    }

    public String getAccordionButtonText(int index) {
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(HomePageLocators.ACCORDION_BUTTONS)
        );
        return buttons.get(index).getText();
    }
}