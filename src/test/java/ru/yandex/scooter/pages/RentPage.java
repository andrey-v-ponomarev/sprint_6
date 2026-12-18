package ru.yandex.scooter.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class RentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public RentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillDate(String date) {
        WebElement dateInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(RentPageLocators.DATE_INPUT)
        );
        dateInput.clear();
        dateInput.sendKeys(date);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void selectRentalPeriod(String period) {

        try {
            WebElement body = driver.findElement(org.openqa.selenium.By.tagName("body"));
            body.click();
            Thread.sleep(300);
        } catch (Exception e) {

        }

        WebElement dropdown = driver.findElement(RentPageLocators.RENTAL_PERIOD_DROPDOWN);

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", dropdown
        );

        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(RentPageLocators.RENTAL_PERIOD_OPTIONS));

        List<WebElement> options = driver.findElements(RentPageLocators.RENTAL_PERIOD_OPTIONS);
        for (WebElement option : options) {
            if (option.getText().contains(period)) {
                option.click();
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                break;
            }
        }
    }

    public void selectBlackScooter() {
        WebElement checkbox = driver.findElement(RentPageLocators.BLACK_SCOOTER_CHECKBOX);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", checkbox
        );
        wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
    }


    public void selectGreyScooter() {
        WebElement checkbox = driver.findElement(RentPageLocators.GREY_SCOOTER_CHECKBOX);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", checkbox
        );
        wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
    }

    public void fillComment(String comment) {
        WebElement commentInput = driver.findElement(RentPageLocators.COMMENT_INPUT);
        commentInput.clear();
        commentInput.sendKeys(comment);
    }

    public void clickOrderButton() {
        WebElement button = driver.findElement(RentPageLocators.ORDER_BUTTON);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(RentPageLocators.MODAL_YES_BUTTON)).click();
    }

    public void cancelOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(RentPageLocators.MODAL_NO_BUTTON)).click();
    }

    public void clickBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(RentPageLocators.BACK_BUTTON)).click();
    }

    public boolean isPageDisplayed() {
        try {
            return driver.findElement(RentPageLocators.PAGE_HEADER).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillRentForm(String date, String period, String color, String comment) throws InterruptedException {
        fillDate(date);
        selectRentalPeriod(period);
        Thread.sleep(300);

        if ("black".equalsIgnoreCase(color)) {
            selectBlackScooter();
        } else if ("grey".equalsIgnoreCase(color)) {
            selectGreyScooter();
        }

        Thread.sleep(300);
        fillComment(comment);
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(RentPageLocators.MODAL_CONTAINER));
            String headerText = driver.findElement(RentPageLocators.MODAL_HEADER).getText();
            return headerText.contains("Заказ оформлен");
        } catch (Exception e) {
            return false;
        }
    }

    public String getOrderNumber() {
        try {
            String text = driver.findElement(RentPageLocators.MODAL_SUCCESS_TEXT).getText();
            String[] parts = text.split(": ");
            if (parts.length > 1) {
                return parts[1].split("\\.")[0].trim();
            }
        } catch (Exception e) {
            return "";
        }
        return "";
    }

    public boolean isConfirmationModalDisplayed() {
        try {
            WebElement header = driver.findElement(RentPageLocators.MODAL_HEADER);
            return header.isDisplayed() && header.getText().contains("Хотите оформить заказ");
        } catch (Exception e) {
            return false;
        }
    }

    public void clickViewStatusButton() {
        wait.until(ExpectedConditions.elementToBeClickable(RentPageLocators.MODAL_VIEW_STATUS_BUTTON)).click();
    }
}