package ua.kpi;

import ua.kpi.task1.LongestLineFinder;
import ua.kpi.task2.CaesarReader;
import ua.kpi.task2.CaesarWriter;
import ua.kpi.task3.HtmlTagCounter;

import java.io.*;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        runTask1();
        runTask2();
        runTask3();
    }

    private static void runTask1() {
        System.out.println("\n===== Завдання 1. Пошук рядка =====");

        LongestLineFinder file = new LongestLineFinder("data/input.txt");

        String line = file.findLongestLine();

        System.out.println(line);
    }

    private static void runTask2() {
        System.out.println("\n===== Завдання 2. Шифрування та дешифрування =====");
        System.out.println("Результати виконання збережено у файлах:");
        System.out.println("input.txt     — початковий текст");
        System.out.println("encrypted.txt — зашифрований текст");
        System.out.println("decrypted.txt — дешифрований текст");

        try(FileReader input = new FileReader("data/input.txt");
            CaesarWriter encrypted = new CaesarWriter(new FileWriter("data/encrypted.txt"), 'J')) {
            int c;

            while ((c = input.read()) !=-1){
                encrypted.write(c);
            }
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
            return;
        }

        System.out.println("Файл успішно зашифровано!");

        try(CaesarReader encrypted = new CaesarReader(new FileReader("data/encrypted.txt"), 'J');
            FileWriter decrypted = new FileWriter("data/decrypted.txt");) {
            int c;

            while ((c = encrypted.read()) !=-1){
                decrypted.write(c);
            }
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
            return;
        }
        System.out.println("Файл успішно дешифровано!");
    }

    private static void runTask3() {
        System.out.println("\n===== Завдання 3. Підрахунок HTML-тегів =====");

        HtmlTagCounter counting = new HtmlTagCounter("https://example.com");
        Map<String, Integer> sorting =  counting.countTags();

        if (sorting == null){
            System.out.println("Не вдалося отримати HTML-код сторінки!");
            return;
        }

        Map<String, Integer> byName = counting.sortByName(sorting);
        List<Map.Entry<String, Integer>> byFrequency = counting.sortByFrequency(sorting);

        System.out.println("\n===== Сортування тегів за назвою =====");

        for (Map.Entry<String, Integer> entry : byName.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\n===== Сортування тегів за частотою =====");

        for (Map.Entry<String, Integer> entry : byFrequency) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

}