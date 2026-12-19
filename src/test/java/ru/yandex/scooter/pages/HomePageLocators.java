package ru.yandex.scooter.pages;

import org.openqa.selenium.By;

public class HomePageLocators {

    // ===== HEADER =====
    // Логотип Yandex
    public static final By YANDEX_LOGO = By.className("Header_LogoYandex__3TSOI");

    // Логотип Scooter
    public static final By SCOOTER_LOGO = By.className("Header_LogoScooter__3lsAR");

    // Дисклеймер "Учебный тренажер"
    public static final By DISCLAIMER_TEXT = By.className("Header_Disclaimer__3VEni");

    // Кнопка "Заказать" в верхней части страницы
    public static final By ORDER_BUTTON_TOP = By.xpath("//div[@class='Header_Nav__AGCXC']//button[@class='Button_Button__ra12g']");

    // Кнопка "Статус заказа"
    public static final By ORDER_STATUS_BUTTON = By.className("Header_Link__1TAG7");

    // Поле ввода номера заказа в поиске
    public static final By ORDER_NUMBER_INPUT = By.className("Header_Input__xIoUq");

    // Кнопка "Go!" для поиска заказа
    public static final By SEARCH_GO_BUTTON = By.className("Header_Button__28dPO");

    // ===== ГЛАВНЫЙ РАЗДЕЛ (FIRST PART) =====
    // Изображение самоката
    public static final By SCOOTER_IMAGE = By.className("Home_Scooter__3YdJy");

    // Схема самоката (blueprint)
    public static final By BLUEPRINT_IMAGE = By.className("Home_BluePrint__TGX2n");

    // Стрелка "Скролл вниз"
    public static final By ARROW_DOWN = By.className("Home_ArrowDown__fnDme");

    // Главный заголовок "Самокат на пару дней"
    public static final By MAIN_HEADER = By.className("Home_Header__iJKdX");

    // Подзаголовок
    public static final By SUB_HEADER = By.className("Home_SubHeader__zwi_E");

    // Таблица с характеристиками самоката
    public static final By SPECS_TABLE = By.className("Home_Table__2kPxP");

    // ===== РАЗДЕЛ "КАК ЭТО РАБОТАЕТ" =====
    // Контейнер "Как это работает"
    public static final By HOW_IT_WORKS_SECTION = By.className("Home_ThirdPart__LSTEE");

    // Элементы roadmap (этапы процесса)
    public static final By ROADMAP_ITEMS = By.className("Home_StatusBrick__1PsW9");

    // Кнопка "Заказать" внизу страницы
    public static final By ORDER_BUTTON_BOTTOM = By.xpath("//div[@class='Home_FinishButton__1_cWm']//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    // ===== FAQ РАЗДЕЛ "ВОПРОСЫ О ВАЖНОМ" =====
    // Контейнер FAQ
    public static final By FAQ_SECTION = By.className("Home_FourPart__1uthg");

    // Заголовок "Вопросы о важном"
    public static final By FAQ_TITLE = By.xpath("//div[@class='Home_SubHeader__zwi_E'][contains(text(), 'Вопросы о важном')]");

    // Контейнер всех аккордеонов
    public static final By FAQ_CONTAINER = By.className("Home_FAQ__3uVm4");

    // Все кнопки аккордеона (вопросы)
    public static final By ACCORDION_BUTTONS = By.className("accordion__button");

    // Все панели ответов аккордеона
    public static final By ACCORDION_PANELS = By.className("accordion__panel");

    // ===== COOKIE СОГЛАСИЕ =====
    // Контейнер Cookie согласия
    public static final By COOKIE_CONSENT = By.className("App_CookieConsent__1yUIN");

    // Кнопка "да все привыкли"
    public static final By COOKIE_CONFIRM_BUTTON = By.id("rcc-confirm-button");

    // Текст Cookie уведомления
    public static final By COOKIE_TEXT = By.className("App_CookieText__1sbqp");
}