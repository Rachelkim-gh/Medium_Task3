package timeaccounting;

import java.util.Scanner;

public class Main {
    static private final Scanner scanner = new Scanner(System.in);
    static TimeData data = new TimeData();

    public static void TimeData() {
        System.out.print("Enter day of the week: ");
        data.dayOfWeek = scanner.nextLine();

        System.out.print("Enter repair time (seconds): ");
        data.repairTime = scanner.nextInt();

        System.out.print("Enter maintenance time (seconds): ");
        data.maintenanceTime = scanner.nextInt();

        System.out.print("Enter rest time (seconds): ");
        data.restTime = scanner.nextInt();

        System.out.println("\n--- Time Accounting Data ---");
        System.out.println("Day of the week: " + data.dayOfWeek);
        System.out.println("Repair time (seconds): " + data.repairTime);
        System.out.println("Maintenance time (seconds): " + data.maintenanceTime);
        System.out.println("Rest time (seconds): " + data.restTime);

}
    public static void main(String[] args) {
        TimeData();
    }
}
