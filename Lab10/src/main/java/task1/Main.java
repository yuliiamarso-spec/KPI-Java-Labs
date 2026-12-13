package task1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        StringModifier newMod = new StringModifier();

        String original = "World";
        String replacement = "Planet";


        System.out.println("Початковий рядок: " + original);

        newMod.modifyString(original, replacement);

        System.out.println("Змінений рядок: " + original);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть початковий рядок:  ");
        original = scanner.nextLine();

        System.out.println("Введіть нове значення рядка:  " );
        replacement = scanner.nextLine();

        System.out.println("Початковий рядок:  " + original);
        newMod.modifyString(original, replacement);

        System.out.println("Змінений рядок:  " + original);

        scanner.close();

    }
}
