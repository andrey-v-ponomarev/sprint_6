package ru.yandex.scooter.pages;

import org.openqa.selenium.By;


public class RentPageLocators {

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

    // Заголовок страницы "Про аренду"
    public static final By PAGE_HEADER = By.xpath("//div[@class='Order_Header__BZXOb'][text()='Про аренду']");

    // Контейнер формы
    public static final By ORDER_FORM = By.className("Order_Form__17u6u");

    // Контейнер выбора даты
    public static final By DATE_PICKER_CONTAINER = By.className("Order_MixedDatePicker__3qiay");

    // Поле ввода даты "Когда привезти самокат"
    public static final By DATE_INPUT = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Иконка календаря
    public static final By CALENDAR_ICON = By.className("Order_Icon__U8ltz");

    // Контейнер выпадающего списка "Срок аренды"
    public static final By RENTAL_PERIOD_DROPDOWN = By.className("Dropdown-control");

    // Плейсхолдер выпадающего списка "Срок аренды"
    public static final By RENTAL_PERIOD_PLACEHOLDER = By.className("Dropdown-placeholder");

    // Стрелка выпадающего списка
    public static final By RENTAL_PERIOD_ARROW = By.className("Dropdown-arrow");

    // Опции выпадающего списка "Срок аренды"
    public static final By RENTAL_PERIOD_OPTIONS = By.className("Dropdown-option");

    // Контейнер выбора цвета
    public static final By COLOR_CHECKBOXES_CONTAINER = By.className("Order_Checkboxes__3lWSI");

    // Заголовок "Цвет самоката"
    public static final By COLOR_TITLE = By.className("Order_Title__3EKne");

    // Лейбл для чёрного цвета
    public static final By BLACK_COLOR_LABEL = By.xpath("//label[@for='black']");

    // Чекбокс "Чёрный жемчуг"
    public static final By BLACK_SCOOTER_CHECKBOX = By.id("black");

    // Лейбл для серого цвета
    public static final By GREY_COLOR_LABEL = By.xpath("//label[@for='grey']");

    // Чекбокс "Серая безысходность"
    public static final By GREY_SCOOTER_CHECKBOX = By.id("grey");

    // Поле "Комментарий для курьера"
    public static final By COMMENT_INPUT = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Сообщение об ошибке для комментария
    public static final By COMMENT_ERROR = By.xpath("//input[@placeholder='Комментарий для курьера']/following-sibling::div[@class='Input_ErrorMessage__3HvIb']");

    // Контейнер кнопок
    public static final By BUTTONS_CONTAINER = By.className("Order_Buttons__1xGrp");

    // Кнопка "Назад"
    public static final By BACK_BUTTON = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM Button_Inverted__3IF-i']");

    // Кнопка "Заказать"
    public static final By ORDER_BUTTON = By.xpath("//div[@class='Order_Buttons__1xGrp']//button[@class='Button_Button__ra12g Button_Middle__1CSJM'][not(contains(@class, 'Inverted'))]");

    // Оверлей модального окна
    public static final By MODAL_OVERLAY = By.className("Order_Overlay__3KW-T");

    // Контейнер модального окна
    public static final By MODAL_CONTAINER = By.className("Order_Modal__YZ-d3");

    // Заголовок модального окна
    public static final By MODAL_HEADER = By.className("Order_ModalHeader__3FDaJ");

    // Текст в модальном окне (для успешного заказа)
    public static final By MODAL_SUCCESS_TEXT = By.className("Order_Text__2broi");

    // Контейнер кнопок в модальном окне с подтверждением
    public static final By MODAL_CONFIRM_BUTTONS = By.xpath("//div[@class='Order_Modal__YZ-d3']//div[@class='Order_Buttons__1xGrp']");

    // Кнопка "Нет" в модальном окне подтверждения
    public static final By MODAL_NO_BUTTON = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[@class='Button_Button__ra12g Button_Middle__1CSJM Button_Inverted__3IF-i']");

    // Кнопка "Да" в модальном окне подтверждения
    public static final By MODAL_YES_BUTTON = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[@class='Button_Button__ra12g Button_Middle__1CSJM'][not(contains(@class, 'Inverted'))]");

    // Контейнер кнопок для успешного заказа
    public static final By MODAL_SUCCESS_BUTTONS = By.xpath("//div[@class='Order_Modal__YZ-d3']//div[@class='Order_NextButton__1_rCA']");

    // Кнопка "Посмотреть статус" в успешном заказе
    public static final By MODAL_VIEW_STATUS_BUTTON = By.xpath("//div[@class='Order_Modal__YZ-d3']//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
}