package ru.yandex.scooter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillFirstName(String firstName) {
        wait.until(ExpectedConditions.presenceOfElementLocated(OrderPageLocators.FIRST_NAME_INPUT))
                .sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        driver.findElement(OrderPageLocators.LAST_NAME_INPUT).sendKeys(lastName);
    }

    public void fillAddress(String address) {
        driver.findElement(OrderPageLocators.ADDRESS_INPUT).sendKeys(address);
    }

    public void fillMetro(String metro) {
        WebElement metroInput = driver.findElement(OrderPageLocators.METRO_INPUT);
        metroInput.click();
        metroInput.sendKeys(metro);

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(OrderPageLocators.METRO_OPTIONS));
        List<WebElement> options = driver.findElements(OrderPageLocators.METRO_OPTIONS);

        for (WebElement option : options) {
            if (option.getText().contains(metro)) {
                option.click();
                break;
            }
        }
    }

    public void fillPhone(String phone) {
        driver.findElement(OrderPageLocators.PHONE_INPUT).sendKeys(phone);
    }

    public void clickNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(OrderPageLocators.NEXT_BUTTON)).click();
    }

    public boolean isPageDisplayed() {
        try {
            return driver.findElement(OrderPageLocators.PAGE_HEADER).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillOrderForm(String firstName, String lastName, String address, String metro, String phone) {
        fillFirstName(firstName);
        fillLastName(lastName);
        fillAddress(address);
        fillMetro(metro);
        fillPhone(phone);
    }
}