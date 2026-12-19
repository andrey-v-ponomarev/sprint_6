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
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void fillDate(String date) {
        WebElement dateInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(RentPageLocators.DATE_INPUT)
        );
        dateInput.clear();
        dateInput.sendKeys(date);
    }

    public void selectRentalPeriod(String period) {
        // Закрываем календарь если открыт - нажимаем вне календаря
        try {
            WebElement body = driver.findElement(org.openqa.selenium.By.tagName("body"));
            body.click();
        } catch (Exception e) {
            // Игнорируем ошибку
        }

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.RENTAL_PERIOD_DROPDOWN)
        );

        // Скроллим к элементу
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", dropdown
        );

        // Даём время на загрузку
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        dropdown.click();

        List<WebElement> options = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(RentPageLocators.RENTAL_PERIOD_OPTIONS)
        );

        for (WebElement option : options) {
            if (option.getText().contains(period)) {
                option.click();
                break;
            }
        }
    }

    public void selectBlackScooter() {
        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.BLACK_SCOOTER_CHECKBOX)
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", checkbox
        );
        checkbox.click();
    }

    public void selectGreyScooter() {
        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.GREY_SCOOTER_CHECKBOX)
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", checkbox
        );
        checkbox.click();
    }

    public void fillComment(String comment) {
        WebElement commentInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(RentPageLocators.COMMENT_INPUT)
        );
        commentInput.clear();
        commentInput.sendKeys(comment);
    }

    public void clickOrderButton() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.ORDER_BUTTON)
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", button
        );
        button.click();
    }

    public void confirmOrder() {
        WebElement yesButton = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.MODAL_YES_BUTTON)
        );
        yesButton.click();
    }

    public void cancelOrder() {
        WebElement noButton = wait.until(
                ExpectedConditions.elementToBeClickable(RentPageLocators.MODAL_NO_BUTTON)
        );
        noButton.click();
    }

    public boolean isPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(RentPageLocators.PAGE_HEADER)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillRentForm(String date, String period, String color, String comment) {
        fillDate(date);
        selectRentalPeriod(period);

        if ("black".equalsIgnoreCase(color)) {
            selectBlackScooter();
        } else if ("grey".equalsIgnoreCase(color)) {
            selectGreyScooter();
        }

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
            WebElement header = wait.until(
                    ExpectedConditions.presenceOfElementLocated(RentPageLocators.MODAL_HEADER)
            );
            return header.isDisplayed() && header.getText().contains("Хотите оформить заказ");
        } catch (Exception e) {
            return false;
        }
    }
}