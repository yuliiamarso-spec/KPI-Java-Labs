package view;

import controller.SkiPassController;
import localization.LanguageManager;
import model.SkiPassTariff;
import model.SkiPass;
import model.SkiPassType;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.Collection;

public class ConsoleView {
    private final SkiPassController controller;
    private final Scanner scanner;
    private final LanguageManager languageManager;


    public ConsoleView(SkiPassController controller){
        this.controller = controller;
        this.scanner = new Scanner(System.in);
        this.languageManager = new LanguageManager();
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
                case 7 -> changeLanguage();
                case 0 -> {
                    return;
                }
                default -> System.out.println(languageManager.getMessage("message.invalidOption"));
            }
        }
    }

    private void showMenu(){
        System.out.println("========== " + languageManager.getMessage("menu.title") + " ==========");
        System.out.println();
        System.out.println("1. " + languageManager.getMessage("menu.issue"));
        System.out.println("2. " + languageManager.getMessage("menu.block"));
        System.out.println("3. " + languageManager.getMessage("menu.access"));
        System.out.println("4. " + languageManager.getMessage("menu.showAll"));
        System.out.println("5. " + languageManager.getMessage("menu.statistics"));
        System.out.println("6. " + languageManager.getMessage("menu.statisticsByType"));
        System.out.println("7. " + languageManager.getMessage("menu.language"));
        System.out.println("0. " + languageManager.getMessage("menu.exit"));
        System.out.println();
        System.out.print(languageManager.getMessage("input.option") + " ");
    }

    private void issuePass(){
        while (true) {
            System.out.println("========== " + languageManager.getMessage("issue.title") + " ==========");
            System.out.println();
            System.out.println("1. " + languageManager.getMessage("issue.weekday"));
            System.out.println("2. " + languageManager.getMessage("issue.weekend"));
            System.out.println("3. " + languageManager.getMessage("issue.seasonal"));
            System.out.println("0. " + languageManager.getMessage("menu.back"));
            System.out.println();
            System.out.println(languageManager.getMessage("input.option"));

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> issueWeekdayPass();
                case 2 -> issueWeekendPass();
                case 3 -> {
                    SkiPass pass = controller.issueSeasonalPass();
                    long id = pass.getId();
                    System.out.println(languageManager.getMessage("message.passId") + " " + id);
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println(languageManager.getMessage("message.invalidOption"));
            }
        }
    }

    private void issueWeekdayPass(){
        while (true) {
            System.out.println("========== " + languageManager.getMessage("tariff.title") + " ==========");
            System.out.println();
            System.out.println("1. " + languageManager.getMessage("tariff.morning"));
            System.out.println("2. " + languageManager.getMessage("tariff.afternoon"));
            System.out.println("3. " + languageManager.getMessage("tariff.oneDay"));
            System.out.println("4. " + languageManager.getMessage("tariff.twoDays"));
            System.out.println("5. " + languageManager.getMessage("tariff.fiveDays"));
            System.out.println("6. " + languageManager.getMessage("tariff.rides10"));
            System.out.println("7. " + languageManager.getMessage("tariff.rides20"));
            System.out.println("8. " + languageManager.getMessage("tariff.rides50"));
            System.out.println("9. " + languageManager.getMessage("tariff.rides100"));
            System.out.println("0. " + languageManager.getMessage("menu.back"));
            System.out.println();
            System.out.println(languageManager.getMessage("input.option"));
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
                    System.out.println(languageManager.getMessage("message.invalidOption"));
                    continue;
                }
            }
            System.out.println(languageManager.getMessage("input.startDate"));
            String inputDate = scanner.next();

            LocalDate startDate = LocalDate.parse(inputDate);
            SkiPass pass = controller.issueWeekdayPass(startDate, tariff);
            long id = pass.getId();
            System.out.println(languageManager.getMessage("message.passId") + " " + id);
        }
    }

    private void issueWeekendPass(){
        while (true) {
            System.out.println("========== " + languageManager.getMessage("tariff.title") + " ==========");
            System.out.println();
            System.out.println("1. " + languageManager.getMessage("tariff.morning"));
            System.out.println("2. " + languageManager.getMessage("tariff.afternoon"));
            System.out.println("3. " + languageManager.getMessage("tariff.oneDay"));
            System.out.println("4. " + languageManager.getMessage("tariff.twoDays"));
            System.out.println("5. " + languageManager.getMessage("tariff.rides10"));
            System.out.println("6. " + languageManager.getMessage("tariff.rides20"));
            System.out.println("7. " + languageManager.getMessage("tariff.rides50"));
            System.out.println("8. " + languageManager.getMessage("tariff.rides100"));
            System.out.println("0. " + languageManager.getMessage("menu.back"));
            System.out.println();
            System.out.println(languageManager.getMessage("input.option"));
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
                case 8 -> tariff = SkiPassTariff.RIDES_100;
                case 0 -> {
                    return;
                }
                default -> {
                    System.out.println(languageManager.getMessage("message.invalidOption"));
                    continue;
                }
            }
            System.out.println(languageManager.getMessage("input.startDate"));
            String inputDate = scanner.next();

            LocalDate startDate = LocalDate.parse(inputDate);
            SkiPass pass = controller.issueWeekendPass(startDate, tariff);
            long id = pass.getId();
            System.out.println(languageManager.getMessage("message.passId") + " " + id);
        }
    }

    private void blockPass(){
        System.out.println(languageManager.getMessage("input.passId"));
        long inputId = scanner.nextLong();
        if (controller.blockPass(inputId)) {
            System.out.println(languageManager.getMessage("block.success"));
        } else {
            System.out.println(languageManager.getMessage("block.notFound"));
        }
    }

    private void checkAccess(){
        System.out.println(languageManager.getMessage("input.passId"));
        long inputId = scanner.nextLong();
        boolean access = controller.checkAccess(inputId);
        if (access){
            System.out.println(languageManager.getMessage("message.accessGranted"));
        }
        else{
            System.out.println(languageManager.getMessage("message.accessDenied"));
        }
    }

    private void showAllPasses(){
        Collection<SkiPass>allPasses  = controller.getAllPasses();
        for(SkiPass pass : allPasses){
            System.out.println(
                    languageManager.getMessage("pass.id") + " " + pass.getId() + "\n" +
                    languageManager.getMessage("pass.type") + " " + languageManager.getMessage("type." + pass.getType().name()) + "\n" +
                    languageManager.getMessage("pass.startDate") + " " + pass.getStartDate() + "\n" +
                    languageManager.getMessage("pass.endDate") + " " + (pass.getEndDate() == null ? languageManager.getMessage("pass.noExpiration") : pass.getEndDate()) + "\n" +
                    languageManager.getMessage("pass.remainingRides") + " " + (pass.getRemainingRides() == -1 ? languageManager.getMessage("pass.unlimited") : pass.getRemainingRides()) + "\n" +
                    languageManager.getMessage("pass.blocked") + " " + languageManager.getMessage("boolean." + pass.isBlocked())
            );
            System.out.println("----------------------------------------");
            System.out.println();
        }
    }

    private void showStatistics(){
        System.out.println("========== " + languageManager.getMessage("statistics.title") + " ==========");
        System.out.println();
        int allowed = controller.getAllowedCount();
        System.out.println(languageManager.getMessage("statistics.allowed") + " " + allowed);
        int denied = controller.getDeniedCount();
        System.out.println(languageManager.getMessage("statistics.denied") + " " + denied);
    }

    private void showStatisticsByType(){
        System.out.println("========== " + languageManager.getMessage("statistics.byType") + " ==========");
        System.out.println();

        for(SkiPassType type : SkiPassType.values()){
            int allowed = controller.getAllowedByType(type);
            int denied = controller.getDeniedByType(type);

            System.out.println(
                    languageManager.getMessage("type." + type.name()) + "\n" +
                            languageManager.getMessage("statistics.allowed") + " " + allowed + "\n" +
                            languageManager.getMessage("statistics.denied") + " " + denied + "\n"
            );
        }
    }

    private void changeLanguage(){
        System.out.println("========== " + languageManager.getMessage("language.title") + " ==========");
        System.out.println();
        System.out.println("1. " + languageManager.getMessage("language.uk"));
        System.out.println("2. " + languageManager.getMessage("language.en"));
        System.out.println("0. " + languageManager.getMessage("menu.back"));
        System.out.println();
        System.out.println(languageManager.getMessage("input.option"));

        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> languageManager.setLanguage("uk");
            case 2 -> languageManager.setLanguage("en");
            case 0 -> {
                return;
            }
            default -> {
                System.out.println(languageManager.getMessage("message.invalidOption"));
                return;
            }
        }
        System.out.println(languageManager.getMessage("language.changed"));
    }
}
