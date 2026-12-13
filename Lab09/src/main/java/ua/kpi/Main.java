package ua.kpi;

import ua.kpi.task1.BankTask;
import ua.kpi.task2.ProducerConsumerTask;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("             ЛАБОРАТОРНА РОБОТА № 9");
        System.out.println("            Синхронізація потоків");
        System.out.println("==================================================");

        System.out.println("1. Переказ коштів");
        System.out.println("2. Виробник-споживач (Producer-Consumer)");
        System.out.println("0. Вихід");
        System.out.print("\nОберіть завдання: ");

        switch (scanner.nextLine()) {
            case "1" -> {
                System.out.println("\nЗАВДАННЯ 1. Переказ коштів\n");
                BankTask bankTask = new BankTask();
                bankTask.run();
            }
            case "2" -> {
                System.out.println("\nЗАВДАННЯ 2. Виробник-споживач\n");
                ProducerConsumerTask task = new ProducerConsumerTask();
                task.run();
            }
            case "0" -> {
                return;
            }
            default -> {
                System.out.println("Некоректний вибір!");
                return;
            }
        }

        System.out.println("\n==================================================");
        System.out.println("           Виконання завдання завершено");
        System.out.println("==================================================");
    }
}