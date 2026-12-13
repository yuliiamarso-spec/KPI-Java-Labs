package ua.kpi;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] lines = {
                "I love Java",
                "Hello World",
                "Java is a programming language",
                "Good morning"
        };

        int sum = 0;

        for (int i = 0; i < lines.length; i++){
            sum = sum + lines[i].length();
        }

        double average = (double) sum / lines.length;

        int countGreater = 0;
        int countLess = 0;

        for (int i = 0; i < lines.length; i++){
            if(lines[i].length() > average){
                countGreater++;
            }
            else if (lines[i].length() < average){
                countLess++;
            }
        }

        String[] greater = new String[countGreater];
        String[] less = new String[countLess];

        int indexGreater = 0;
        int indexLess = 0;

        for (int i = 0; i < lines.length; i++){
            if(lines[i].length() > average){
                greater[indexGreater] = lines[i];
                indexGreater++;
            }
            else if (lines[i].length() < average){
                less[indexLess] = lines[i];
                indexLess++;

            }
        }

        System.out.println("Сумарна довжина рядків: " + sum);
        System.out.println("Середня довжина рядків: " + average);

        System.out.println("Рядки, довжина яких більша середньої");
            for (int i = 0; i < greater.length; i++){
                System.out.println(greater[i]);
            }

        System.out.println("Рядки, довжина яких менша середньої");
        for (int i = 0; i < less.length; i++){
            System.out.println(less[i]);
        }
    }
}