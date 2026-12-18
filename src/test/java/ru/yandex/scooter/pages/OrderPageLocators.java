package ru.yandex.scooter.pages;

import org.openqa.selenium.By;

public class OrderPageLocators {


    // Логотип Yandex
    public static final By YANDEX_LOGO = By.className("Header_LogoYandex__3TSOI");

    // Логотип Scooter
    public static final By SCOOTER_LOGO = By.className("Header_LogoScooter__3lsAR");

    // Кнопка "Заказать" в header
    public static final By ORDER_BUTTON_HEADER = By.xpath("//div[@class='Header_Nav__AGCXC']//button[@class='Button_Button__ra12g']");

    // Кнопка "Статус заказа"
    public static final By ORDER_STATUS_BUTTON = By.className("Header_Link__1TAG7");

    // Контейнер контента
    public static final By ORDER_CONTENT = By.className("Order_Content__bmtHS");

    // Заголовок страницы "Для кого самокат"
    public static final By PAGE_HEADER = By.xpath("//div[@class='Order_Header__BZXOb'][text()='Для кого самокат']");

    // Контейнер формы
    public static final By ORDER_FORM = By.className("Order_Form__17u6u");

    // Поле "Имя" (обязательное)
    public static final By FIRST_NAME_INPUT = By.xpath("//input[@placeholder='* Имя']");

    // Сообщение об ошибке для имени
    public static final By FIRST_NAME_ERROR = By.xpath("//input[@placeholder='* Имя']/following-sibling::div[@class='Input_ErrorMessage__3HvIb']");

    // Поле "Фамилия" (обязательное)
    public static final By LAST_NAME_INPUT = By.xpath("//input[@placeholder='* Фамилия']");

    // Сообщение об ошибке для фамилии
    public static final By LAST_NAME_ERROR = By.xpath("//input[@placeholder='* Фамилия']/following-sibling::div[@class='Input_ErrorMessage__3HvIb']");

    // Поле "Адрес: куда привезти заказ" (обязательное)
    public static final By ADDRESS_INPUT = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Сообщение об ошибке для адреса
    public static final By ADDRESS_ERROR = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']/following-sibling::div[@class='Input_ErrorMessage__3HvIb']");

    // Поле "Станция метро" (обязательное, выпадающий список)
    public static final By METRO_INPUT = By.xpath("//input[@placeholder='* Станция метро']");

    // Контейнер выпадающего списка метро
    public static final By METRO_DROPDOWN = By.className("select-search__value");

    // Опции метро в dropdown
    public static final By METRO_OPTIONS = By.className("select-search__option");

    // Поле "Телефон: на него позвонит курьер" (обязательное)
    public static final By PHONE_INPUT = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Сообщение об ошибке для телефона
    public static final By PHONE_ERROR = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']/following-sibling::div[@class='Input_ErrorMessage__3HvIb']");

    // Кнопка "Далее"
    public static final By NEXT_BUTTON = By.xpath("//div[@class='Order_NextButton__1_rCA']//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Кнопка Cookie согласия
    public static final By COOKIE_CONFIRM_BUTTON = By.id("rcc-confirm-button");
}