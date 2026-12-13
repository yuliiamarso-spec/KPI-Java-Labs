package view;

import model.*;
import storage.PassengerStorage;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;
    private final List<Human> passengers;
    private final List<Vehicle<?>> vehicles;
    private final Road road;
    private final PassengerStorage storage;
    private long nextId;

    public ConsoleMenu(){
        this.scanner = new Scanner(System.in);
        this.passengers = new ArrayList<>();
        this.vehicles = new ArrayList<>();
        this.road = new Road();
        this.storage = new PassengerStorage("passengers.dat");
        this.nextId = 1;
    }

    public void run(){
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> createPassenger();
                case 2 -> createVehicle();
                case 3 -> showPassengers();
                case 4 -> showVehicles();
                case 5 -> boardPassenger();
                case 6 -> unboardPassenger();
                case 7 -> addVehicleToRoad();
                case 8 -> System.out.println("Кількість пасажирів: " + road.getCountOfHumans());
                case 9 -> savePassengers();
                case 10 -> loadPassengers();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Невірний вибір!");
            }
        }
    }
    private void showMenu(){
        System.out.println("""
        ========== ТРАНСПОРТНА СИСТЕМА ==========
        
        1. Створити пасажира
        2. Створити транспортний засіб
        3. Переглянути список пасажирів
        4. Переглянути транспортні засоби
        5. Посадити пасажира
        6. Висадити пасажира
        7. Додати транспортний засіб на дорогу
        8. Підрахувати кількість пасажирів на дорозі
        9. Зберегти пасажирів у файл
        10. Завантажити пасажирів із файлу
        0. Завершити роботу програми

        """);
        System.out.print("Зробіть вибір: ");
    }
    private void createPassenger(){
        while (true) {
            System.out.println("""
        ========== Створення пасажира обраного типу ==========
        
        1. Людина
        2. Пожежник
        3. Поліцейський
        0. Повернутися до головного меню
        """);
            System.out.println("Зробіть вибір: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                return;
            }
            switch (choice) {
                case 1 -> passengers.add(new Human(nextId));
                case 2 -> passengers.add(new Firefighter(nextId));
                case 3 -> passengers.add(new PoliceOfficer(nextId));
                default -> {
                    System.out.println("Невірний вибір!");
                    continue;
                }
            }
            nextId++;
            System.out.println("Пасажира успішно створено!");
        }
    }

    private void createVehicle(){
        while (true) {
            System.out.println("""
        ===== Тип транспортного засобу =====
        
        1. Автобус
        2. Таксі
        3. Пожежний автомобіль
        4. Поліцейський автомобіль
        0. Повернутися до головного меню
        
        """);
            System.out.println("Зробіть вибір: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                return;
            }

            System.out.println("Введіть максимальну кількість місць у транспортному засобі");
            int maxSeats = scanner.nextInt();

            if(maxSeats > 0) {

                switch (choice) {
                    case 1 -> vehicles.add(new Bus(maxSeats));
                    case 2 -> vehicles.add(new Taxi(maxSeats));
                    case 3 -> vehicles.add(new FireTruck(maxSeats));
                    case 4 -> vehicles.add(new PoliceCar(maxSeats));
                    default -> {
                        System.out.println("Невірний вибір!");
                        continue;
                    }
                }
                System.out.println("Транспортний засіб успішно створено!");
            } else {
            System.out.println("Некоректна кількість місць!");
            }
        }
    }

    private void showPassengers(){
        System.out.println("""
        ===== Перегляд списку пасажирів =====
        
        """);

        if (passengers.isEmpty()) {
            System.out.println("Список пасажирів порожній!");
            return;
        }
        for(Human passenger : passengers){
            System.out.println(passenger);
        }
    }

    private void showVehicles(){
        System.out.println("""
        ===== Перегляд списку транспортних засобів =====
        
        """);

        if (vehicles.isEmpty()) {
            System.out.println("Список транспортних засобів порожній!");
            return;
        }
        int number = 1;
        for(Vehicle<?> vehicle  : vehicles){
            System.out.printf("%d. %s | Місць: %d | Зайнято: %d%n",
                    number,
                    vehicle.getClass().getSimpleName(),
                    vehicle.getMaxSeats(),
                    vehicle.getOccupiedSeats());

                    number++;
        }
    }

    private void boardPassenger(){
        System.out.println("""
        ===== Посадка пасажира =====
        
        """);

        if (passengers.isEmpty() || vehicles.isEmpty()) {
            System.out.println("Відсутні пасажири або транспортні засоби!");
            return;
        }

        showPassengers();

        System.out.println("Введіть ID пасажира: ");
        long inputId = scanner.nextLong();

        Human selectedPassenger = null;

        for(Human passenger : passengers){

            if (passenger.getId() == inputId){
                selectedPassenger = passenger;

                break;
            }
        }

        if (selectedPassenger == null) {
            System.out.println("Пасажира не знайдено!");
            return;
        }

        for (Vehicle<?> vehicle : vehicles) {
            if (vehicle.containsPassenger(selectedPassenger)) {
                System.out.println("Пасажир вже знаходиться у транспортному засобі!");
                return;
            }
        }

        showVehicles();

        System.out.println("Введіть номер транспортного засобу: ");
        int choice = scanner.nextInt();

        if (choice < 1 || choice > vehicles.size()) {
            System.out.println("Помилка вводу!");
            return;
        }

        Vehicle<?> selectedVehicle = vehicles.get(choice - 1);

        try {
            boolean added;

            if (selectedVehicle instanceof Bus bus) {
                added = bus.addPassenger(selectedPassenger);
            } else if (selectedVehicle instanceof Taxi taxi) {
                added = taxi.addPassenger(selectedPassenger);
            } else if (selectedVehicle instanceof FireTruck fireTruck
                    && selectedPassenger instanceof Firefighter firefighter) {
                added = fireTruck.addPassenger(firefighter);
            } else if (selectedVehicle instanceof PoliceCar policeCar
                    && selectedPassenger instanceof PoliceOfficer policeOfficer) {
                added = policeCar.addPassenger(policeOfficer);
            } else {
                System.out.println("Несумісний тип пасажира та транспортного засобу!");
                return;
            }
            if (added) {
                System.out.println("Пасажира успішно додано у транспортний засіб!");
            }else{
                System.out.println("Пасажир вже знаходиться у транспортному засобі!");
            }

        }
        catch (NoAvailableSeatsException e){
            System.out.println(e.getMessage());
        }
    }

    private void unboardPassenger(){
        System.out.println("""
        ===== Висадка пасажира =====
        
        """);

        if (passengers.isEmpty() || vehicles.isEmpty()) {
            System.out.println("Відсутні пасажири або транспортні засоби!");
            return;
        }

        showPassengers();

        System.out.println("Введіть ID пасажира: ");
        long inputId = scanner.nextLong();

        Human selectedPassenger = null;

        for(Human passenger : passengers){

            if (passenger.getId() == inputId){
                selectedPassenger = passenger;

                break;
            }
        }
        if (selectedPassenger == null) {
            System.out.println("Пасажира не знайдено!");
            return;
        }

        showVehicles();

        System.out.println("Введіть номер транспортного засобу: ");
        int choice = scanner.nextInt();

        if (choice < 1 || choice > vehicles.size()) {
            System.out.println("Помилка вводу!");
            return;
        }

        Vehicle<?> selectedVehicle = vehicles.get(choice - 1);

        try {
            if (selectedVehicle instanceof Bus bus) {
                bus.removePassenger(selectedPassenger);
            } else if (selectedVehicle instanceof Taxi taxi) {
                taxi.removePassenger(selectedPassenger);
            } else if (selectedVehicle instanceof FireTruck fireTruck
                    && selectedPassenger instanceof Firefighter firefighter) {
                fireTruck.removePassenger(firefighter);
            } else if (selectedVehicle instanceof PoliceCar policeCar
                    && selectedPassenger instanceof PoliceOfficer policeOfficer) {
                policeCar.removePassenger(policeOfficer);
            } else {
                System.out.println("Несумісний тип пасажира та транспортного засобу!");
                return;
            }
            System.out.println("Пасажира успішно висаджено!");

        }
        catch (PassengerNotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    private void addVehicleToRoad(){
        if (vehicles.isEmpty()) {
            System.out.println("Список транспортних засобів порожній!");
            return;
        }

        showVehicles();

        System.out.println("Введіть номер транспортного засобу: ");
        int choice = scanner.nextInt();

        if (choice < 1 || choice > vehicles.size()) {
            System.out.println("Помилка вводу!");
            return;
        }

        Vehicle<?> selectedVehicle = vehicles.get(choice - 1);

        if (road.addCarToRoad(selectedVehicle)) {

            System.out.println("Транспортний засіб успішно додано на дорогу!");
        }else {
            System.out.println("Транспортний засіб вже знаходиться на дорозі!");
        }
    }

    private void savePassengers(){
        System.out.println("""
        ===== Зберегти пасажирів у файл =====
        
        """);
        storage.save(passengers);
    }

    private void loadPassengers(){
        System.out.println("""
        ===== Завантажити пасажирів із файлу =====
        
        """);

        for (Vehicle<?> vehicle : vehicles) {
            if (vehicle.getOccupiedSeats() > 0) {
                System.out.println("Перед завантаженням необхідно висадити всіх пасажирів!");
                return;
            }
        }

        List<Human> loadedPassengers = storage.load();

        if (loadedPassengers == null) {
            return;
        }

        passengers.clear();

        passengers.addAll(loadedPassengers);

        long maxId = 0;

        for (Human passenger : passengers){
            if (passenger.getId() > maxId){
                maxId = passenger.getId();
            }
        }
        nextId = maxId + 1;
        System.out.println("Список пасажирів успішно відновлено!");
    }
}
