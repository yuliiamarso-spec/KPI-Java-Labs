package ua.kpi;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student marso = new Student("Yuliia", "Marso", 36, 2025, 3,
                "ZPI-zp51", 	"F2", 99.9);

    Gson gson = new GsonBuilder().setPrettyPrinting().create();

    String jsonString = gson.toJson(marso);

    System.out.println(jsonString);

    Student marso2 = gson.fromJson(jsonString, Student.class);

    System.out.println(marso2.toString());

    boolean result = marso.equals(marso2);

    System.out.println("Object comparison: " + result);

    System.out.println("Hash code of marso: " + marso.hashCode());

    System.out.println("Hash code of marso2: " + marso2.hashCode());

    System.out.println("Hash codes are equal: " + (marso.hashCode() == marso2.hashCode()));

    }

}