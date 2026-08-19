import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        checkLeapYear(2021); //невисокосный год
        checkLeapYear(2020); //високосный год
        checkLeapYear(1900); //невисокосный год
        checkLeapYear(2000); //високосный год
        checkLeapYear(2026); //невисокосный год

        System.out.println("Задача 2");
        recommendAppVersion(0, 2020); //"Установите облегченную версию приложения для iOS по ссылке"
        recommendAppVersion(1, 2020); //"Установите облегченную версию приложения для Android по ссылке"
        recommendAppVersion(0, 2026); //"Установите обычную версию приложения для iOS"
        recommendAppVersion(1, 2026); //"Установите обычную версию приложения для Android"
        recommendAppVersion(2, 2026); //"Ошибка: неверный тип ОС. Используйте 0 для iOS или 1 для Android"

        System.out.println("Задача 3");
        int deliveryDistance = 101;
        int days = calculateDeliveryDays(deliveryDistance);
        if (days == 4) {
            System.out.println("Доставки нет: расстояние превышает 100 км");
        } else {
            System.out.println("Потребуется дней: " + days);
        }
    }

    // Метод к задаче 1:
    public static void checkLeapYear(int year) {
        boolean isLeapYear = false;
        if (year % 400 == 0) {
            isLeapYear = true;
        } else if (year % 100 == 0) {
            isLeapYear = false;
        } else if (year % 4 == 0) {
            isLeapYear = true;
        }
        if (isLeapYear) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // Метод к задаче 2:
    public static void recommendAppVersion(int osType, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        String osName;
        if (osType == 0) {
            osName = "iOS";
        } else if (osType == 1) {
            osName = "Android";
        } else {
            System.out.println("Ошибка: неверный тип ОС. Используйте 0 для iOS или 1 для Android");
            return;
        }
        String appVersion;
        if (clientDeviceYear < currentYear) {
            appVersion = "облегченную";
        } else {
            appVersion = "обычную";
        }
        System.out.println("Установите " + appVersion + " версию приложения для " + osName);
    }

    // Метод к задаче 3:
    public static int calculateDeliveryDays(int deliveryDistance) {
        int days = 0;
        if (deliveryDistance <= 20) {
            days = 1;
        } else if (deliveryDistance <= 60) {
            days = 2;
        } else if (deliveryDistance <= 100) {
            days = 3;
        } else {
            return 4; // Доставки нет (свыше 100 км)
        }
        return days;
    }
}