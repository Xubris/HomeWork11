import java.time.LocalDate;
public class Main {
        public static void main(String[] args) {
                    System.out.println("Задача #1: Проверка года на високосность");
                    checkLeapYear(2020);
                    checkLeapYear(2026);
                    checkLeapYear(1986);
                    checkLeapYear(2003);

                    System.out.println("\nЗадача 2: Рекомендация версии приложения");
                    recommendAppVersion(0, 2014);
                    recommendAppVersion(1, 2016);
                    recommendAppVersion(0, 2015);
                    recommendAppVersion(1, 2010);
                    recommendAppVersion(2, 2020);

                    System.out.println("\nЗадача 3: Расчёт дней доставки");
                    calculateAndPrintDelivery(15);
                    calculateAndPrintDelivery(45);
                    calculateAndPrintDelivery(95);
                    calculateAndPrintDelivery(120);
                    calculateAndPrintDelivery(20);
                    calculateAndPrintDelivery(60);
                    calculateAndPrintDelivery(100);
                }

                public static void checkLeapYear(int year) {
                    boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

                    if (isLeap) {
                        System.out.println(year + " год — високосный год");
                    } else {
                        System.out.println(year + " год — не високосный год");
                    }
                }

                public static void recommendAppVersion(int osType, int clientDeviceYear) {
                    int currentYear = LocalDate.now().getYear();

                    if (clientDeviceYear < currentYear && clientDeviceYear < 2015) {
                        if (osType == 0) {
                            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                        } else if (osType == 1) {
                            System.out.println("Установите облегченную версию приложения для Android по ссылке");
                        } else {
                            System.out.println("Неизвестная операционная система (код: " + osType + ")");
                        }
                    } else {
                        if (osType == 0) {
                            System.out.println("Установите обычную версию приложения для iOS по ссылке");
                        } else if (osType == 1) {
                            System.out.println("Установите обычную версию приложения для Android по ссылке");
                        } else {
                            System.out.println("Неизвестная операционная система (код: " + osType + ")");
                        }
                    }
                }

                public static int calculateDeliveryDays(int deliveryDistance) {
                    if (deliveryDistance <= 20) {
                        return 1;
                    } else if (deliveryDistance <= 60) {
                        return 2;
                    } else if (deliveryDistance <= 100) {
                        return 3;
                    } else {
                        return -1;
                    }
                }

                public static void calculateAndPrintDelivery(int distance) {
                    int days = calculateDeliveryDays(distance);

                    if (days == -1) {
                        System.out.println("Доставка на расстояние " + distance + " км не осуществляется");
                    } else {
                        System.out.println("Потребуется дней: " + days + " (расстояние: " + distance + " км)");
                    }
                }
            }