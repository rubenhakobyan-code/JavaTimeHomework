import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
    }

    static void task1() {
        LocalDate today = LocalDate.now();
        System.out.println("1. Today: " + today);
    }

    static void task2() {
        LocalDate date = LocalDate.parse("2025-12-31");
        System.out.println("2. Date: " + date);
    }

    static void task3() {
        LocalDate birthDate = LocalDate.parse("2000-06-15");
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        System.out.println("3. Age: " + age);
    }

    static void task4() {
        System.out.print("4. Enter a date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        System.out.println("After 100 days: " + date.plusDays(100));
    }

    static void task5() {
        LocalTime now = LocalTime.now();
        System.out.println("5. Time now: " + now);
    }

    static void task6() {
        System.out.println("6. Tokyo: " + ZonedDateTime.now(ZoneId.of("Asia/Tokyo")));
        System.out.println("   New York: " + ZonedDateTime.now(ZoneId.of("America/New_York")));
        System.out.println("   Yerevan: " + ZonedDateTime.now(ZoneId.of("Asia/Yerevan")));
    }

    static void task7() {
        ZonedDateTime yerevan = LocalDateTime.parse("2025-07-26T14:00").atZone(ZoneId.of("Asia/Yerevan"));
        ZonedDateTime london = yerevan.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime losAngeles = yerevan.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));
        System.out.println("7. Yerevan: " + yerevan);
        System.out.println("   London: " + london);
        System.out.println("   Los Angeles: " + losAngeles);
    }

    static void task8() {
        LocalTime start = LocalTime.of(8, 0);
        LocalTime end = LocalTime.of(15, 45);
        Duration duration = Duration.between(start, end);
        System.out.println("8. Difference: " + duration.toHours() + " hours " + duration.toMinutesPart() + " minutes");
    }

    static void task9() {
        System.out.print("9. Enter a date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());
        DayOfWeek day = date.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            System.out.println(day + " - it is weekend");
        } else {
            System.out.println(day + " - it is not Saturday or Sunday");
        }
    }

    static void task10() {
        System.out.println("10. All time zones:");
        for (String zone : ZoneId.getAvailableZoneIds()) {
            System.out.println(zone);
        }
    }
}
