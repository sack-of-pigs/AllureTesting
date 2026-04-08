package ru.netology.delivery.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

public class DataGenerator {
    private DataGenerator() {
    }

    public static String generateDate(int shift) {
        return LocalDate.now().plusDays(shift).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static String generateCity() {
        String[] russianCapitals = {
                "Москва", "Санкт-Петербург", "Севастополь",
                "Екатеринбург", "Нижний Новгород", "Казань",
                "Новосибирск", "Омск", "Самара", "Ростов-на-Дону",
                "Уфа", "Красноярск", "Пермь", "Воронеж", "Волгоград",
                "Краснодар", "Саратов", "Тюмень", "Тольятти", "Ижевск",
                "Барнаул", "Ульяновск", "Иркутск", "Хабаровск", "Ярославль",
                "Владивосток", "Махачкала", "Томск", "Оренбург", "Кемерово",
                "Рязань", "Астрахань", "Набережные Челны", "Пенза", "Липецк",
                "Киров", "Чебоксары", "Балашиха", "Калининград", "Тула",
                "Курск", "Ставрополь", "Улан‑Удэ", "Сочи", "Тверь",
                "Иваново", "Брянск", "Белгород", "Сургут", "Владимир", "Архангельск"
        };
        Random random = new Random();
        return russianCapitals[random.nextInt(russianCapitals.length)];
    }

    public static String generateName(Faker faker) {
        return faker.name().firstName();
    }

    public static String generatePhone(Faker faker) {
        return faker.bothify("###########"); //Возвращает строку из 11 случайных цифр от 0 до 9
        //Иметь конкретный формат телефона не обязательно, т.к.
        //в SUT поле "телефон" теперь автоматически преобразует строку в нужный формат
    }

    public static class Registration {
        private Registration() {
        }

        public static UserInfo generateUser(String locale) {
            Faker faker = new Faker(new Locale(locale));
            return new UserInfo(generateCity(),generateName(faker),generatePhone(faker));
        }
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}