package task1;

import java.lang.reflect.Field;

public class StringModifier {

    public void modifyString(String original, String replacement){

        Class<String> clazz = String.class;

        try{
            Field field = clazz.getDeclaredField("value");

            field.setAccessible(true);

            Object newValue = field.get(replacement);

            field.set(original, newValue);


         }
        catch(NoSuchFieldException e){
            System.out.println(e.getMessage());
        }

        catch(IllegalAccessException e){
            System.out.println(e.getMessage());
        }
    }
}
