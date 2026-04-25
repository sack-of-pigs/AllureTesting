package ru.netology.delivery.test;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class RescheduleTest {
    @BeforeAll
    static void setUpAll() {
        // Добавляем листенер в тестовый класс перед выполнением всех тестов
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    void setup() {
        open("http://localhost:9999");
    }

    @AfterAll
    static void tearDownAll() {
        // Удаляем листенер после выполнения всех тестов
        SelenideLogger.removeListener("allure");
    }

    @Test
    void shouldPlanAndReplanMeeting() {
        //Генерируем пользователя и даты встреч
        var validUser = DataGenerator.Registration.generateUser("ru");
        var daysToAddForFirstMeeting = 4;
        var firstMeetingDate = DataGenerator.generateDate(daysToAddForFirstMeeting);
        var daysToAddForSecondMeeting = 7;
        var secondMeetingDate = DataGenerator.generateDate(daysToAddForSecondMeeting);

        //Назначаем встречу
        $("[data-test-id='city'] input").setValue(validUser.getCity());
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(firstMeetingDate);
        $("[data-test-id='name'] input").setValue(validUser.getName());
        $("[data-test-id='phone'] input").setValue(validUser.getPhone());
        $("[data-test-id='agreement']").click();
        $$("button").find(Condition.text("Запланировать")).click();
        $("[data-test-id='success-notification'] .notification__content")
                .should(Condition.visible, Duration.ofSeconds(15))
                .should(Condition.text("Встреча успешно запланирована на " + firstMeetingDate));

        //Перед назначением новой встречи, нужно очищать поля,
        //а нажимать checkbox снова не нужно

        //Переназначаем встречу на новую дату
        $("[data-test-id='city'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(validUser.getCity());
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(secondMeetingDate);
        $("[data-test-id='name'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(validUser.getName());
        $("[data-test-id='phone'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(validUser.getPhone());
        $$("button").find(Condition.text("Запланировать")).click();
        $("[data-test-id='replan-notification'] .notification__content")
                .should(Condition.visible, Duration.ofSeconds(15))
                .should(Condition.text("У вас уже запланирована встреча на другую дату. Перепланировать?"));
        $$("[data-test-id='replan-notification'] button").find(Condition.text("Перепланировать")).click();
        //После подтверждения перепланирования должно снова появиться уведомление об успешной записи
        $("[data-test-id='success-notification'] .notification__content")
                .should(Condition.visible, Duration.ofSeconds(15))
                .should(Condition.text("Встреча успешно запланирована на " + secondMeetingDate));
    }
}
