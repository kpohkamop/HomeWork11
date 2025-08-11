//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Task 1 - Проверка високосного года
        System.out.println("task 1");
        int year = 2024;
        printLeapYearStatus(year);

        // Task 2 - Рекомендация версии приложения
        System.out.println("task 2");
        int osType = 0; // 0 - iOS, 1 - Android
        int deviceYear = 2014;
        suggestAppVersion(osType, deviceYear);

        // Task 3 - Расчет дней доставки
        System.out.println("task 3");
        int deliveryDistance = 95;
        printDeliveryDays(deliveryDistance);
    }

    // Методы для Task 1
    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }

    public static void printLeapYearStatus(int year) {
        if (isLeapYear(year)) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // Методы для Task 2
    public static void suggestAppVersion(int osType, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        boolean isLightVersionNeeded = checkIfLightVersionNeeded(deviceYear, currentYear);
        printInstallationMessage(osType, isLightVersionNeeded);
    }

    private static boolean checkIfLightVersionNeeded(int deviceYear, int currentYear) {
        return deviceYear < currentYear;
    }

    private static void printInstallationMessage(int osType, boolean isLightVersion) {
        String osName = getOsName(osType);
        String versionType = isLightVersion ? "облегченную версию" : "обычную версию";
        System.out.println("Установите " + versionType + " приложения для " + osName + " по ссылке");
    }

    private static String getOsName(int osType) {
        return osType == 0 ? "iOS" : "Android";
    }

    // Методы для Task 3
    public static void printDeliveryDays(int distance) {
        int deliveryDays = calculateDeliveryDays(distance);
        if (deliveryDays == -1) {
            System.out.println("Доставка невозможна: расстояние превышает 100 км");
        } else {
            System.out.println("Потребуется дней: " + deliveryDays);
        }
    }

    public static int calculateDeliveryDays(int distance) {
        if (distance > 100) {
            return -1;
        } else if (distance > 60) {
            return 3;
        } else if (distance > 20) {
            return 2;
        } else {
            return 1;
        }
    }
}

