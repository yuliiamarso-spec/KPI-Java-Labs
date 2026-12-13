package view;

import controller.SkiPassController;
import model.SkiPassTariff;
import model.SkiPass;
import model.SkiPassType;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.Collection;

public class ConsoleView {
    private final SkiPassController controller;
    private final Scanner scanner;

    public ConsoleView(SkiPassController controller){
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void run(){
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> issuePass();
                case 2 -> blockPass();
                case 3 -> checkAccess();
                case 4 -> showAllPasses();
                case 5 -> showStatistics();
                case 6 -> showStatisticsByType();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void showMenu(){
        System.out.println("""
        ========== SKI-PASS SYSTEM ==========
        
        1. Issue ski-pass
        2. Block ski-pass
        3. Check access
        4. Show all ski-passes
        5. Show general statistics
        6. Show statistics by type
        0. Exit
        
        """);
        System.out.print("Choose an option: ");
    }

    private void issuePass(){
        while (true) {
        System.out.println("""
        ========== ISSUE SKI-PASS ==========
        
        1. Weekday ski-pass
        2. Weekend ski-pass
        3. Seasonal ski-pass
        0. Back
        
        """);
        System.out.println("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> issueWeekdayPass();
                case 2 -> issueWeekendPass();
                case 3 -> {
                            SkiPass pass = controller.issueSeasonalPass();
                            long id = pass.getId();
                            System.out.println("Your ski-pass ID: " + id);
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private void issueWeekdayPass(){
        while (true) {
            System.out.println("""
        ========== CHOOSE TARIFF ==========
                    
        1. Morning (09:00–13:00)
        2. Afternoon (13:00–17:00)
        3. One day
        4. Two days
        5. Five days
        6. 10 rides
        7. 20 rides
        8. 50 rides
        9. 100 rides
        0. Back
       
        """);
            System.out.println("Choose an option: ");
            int choice = scanner.nextInt();
            SkiPassTariff tariff;

            switch (choice) {
                case 1 -> tariff = SkiPassTariff.MORNING;
                case 2 -> tariff = SkiPassTariff.AFTERNOON;
                case 3 -> tariff = SkiPassTariff.ONE_DAY;
                case 4 -> tariff = SkiPassTariff.TWO_DAYS;
                case 5 -> tariff = SkiPassTariff.FIVE_DAYS;
                case 6 -> tariff = SkiPassTariff.RIDES_10;
                case 7 -> tariff = SkiPassTariff.RIDES_20;
                case 8 -> tariff = SkiPassTariff.RIDES_50;
                case 9 -> tariff = SkiPassTariff.RIDES_100;
                case 0 -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid option!");
                    continue;
                }
            }
            System.out.println("Enter start date (YYYY-MM-DD): ");
            String inputDate = scanner.next();

            LocalDate startDate = LocalDate.parse(inputDate);
            SkiPass pass = controller.issueWeekdayPass(startDate, tariff);
            long id = pass.getId();
            System.out.println("Your ski-pass ID: " + id);
        }
    }

    private void issueWeekendPass(){
        while (true) {
            System.out.println("""
        ========== CHOOSE TARIFF ==========
                    
        1. Morning (09:00–13:00)
        2. Afternoon (13:00–17:00)
        3. One day
        4. Two days
        5. 10 rides
        6. 20 rides
        7. 50 rides
        8. 100 rides
        0. Back
                    
        """);
            System.out.println("Choose an option: ");
            int choice = scanner.nextInt();
            SkiPassTariff tariff;

            switch (choice) {
                case 1 -> tariff = SkiPassTariff.MORNING;
                case 2 -> tariff = SkiPassTariff.AFTERNOON;
                case 3 -> tariff = SkiPassTariff.ONE_DAY;
                case 4 -> tariff = SkiPassTariff.TWO_DAYS;
                case 5 -> tariff = SkiPassTariff.RIDES_10;
                case 6 -> tariff = SkiPassTariff.RIDES_20;
                case 7 -> tariff = SkiPassTariff.RIDES_50;
                case 8 -> tariff = SkiPassTariff.RIDES_10;
                case 0 -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid option!");
                    continue;
                }
            }
            System.out.println("Enter start date (YYYY-MM-DD): ");
            String inputDate = scanner.next();

            LocalDate startDate = LocalDate.parse(inputDate);
            SkiPass pass = controller.issueWeekendPass(startDate, tariff);
            long id = pass.getId();
            System.out.println("Your ski-pass ID: " + id);
        }
    }

    private void blockPass() {
        System.out.println("Enter ski-pass ID: ");
        long inputId = scanner.nextLong();

        if (controller.blockPass(inputId)) {
            System.out.println("Ski-pass successfully blocked!");
        } else {
            System.out.println("Ski-pass not found!");
        }
    }

    private void checkAccess(){
        System.out.println("Enter ski-pass ID: ");
        long inputId = scanner.nextLong();
        boolean access = controller.checkAccess(inputId);
        if (access){
            System.out.println("Access granted!");
        }
        else{
            System.out.println("Access denied!");
        }
    }

    private void showAllPasses(){
        Collection<SkiPass>allPasses  = controller.getAllPasses();
        for(SkiPass pass : allPasses){
            System.out.println(pass);
            System.out.println("----------------------------------------");
            System.out.println();
        }
    }

    private void showStatistics(){
        System.out.println("""
        ========== GENERAL STATISTICS ==========  
               
        """);
        int allowed = controller.getAllowedCount();
        System.out.println("Allowed accesses: " + allowed);
        int denied = controller.getDeniedCount();
        System.out.println("Denied accesses: " + denied);
    }

    private void showStatisticsByType(){
        System.out.println("""
        ========== STATISTICS BY TYPE ==========  
               
        """);

        for(SkiPassType type : SkiPassType.values()){
            int allowed = controller.getAllowedByType(type);
            int denied = controller.getDeniedByType(type);

            System.out.println(
                    type + "\n" +
                    "Allowed accesses: " + allowed + "\n" +
                    "Denied accesses: " + denied + "\n"
            );
        }
    }
}
