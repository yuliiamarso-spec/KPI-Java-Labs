package storage;

import java.io.*;
import java.util.List;
import model.Human;

public class PassengerStorage {
    private final String fileName;

    public PassengerStorage(String fileName){
        this.fileName = fileName;
    }

    public void save(List<Human> passengers){
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(fileName))){

            out.writeObject(passengers);
            System.out.println("Список пасажирів успішно збережено у файл!");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public List<Human> load(){
        try(ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(fileName))){
            List<Human> passengers = (List<Human>) in.readObject();
            return passengers;
        }
        catch (IOException | ClassNotFoundException e){
            System.out.println(e.getMessage());
            return null;
        }
    }
}
