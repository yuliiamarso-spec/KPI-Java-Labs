package model;

import java.util.Map;
import java.util.HashMap;
import java.util.Collection;


public class
SkiPassRegistry {
    private final Map<Long, SkiPass> skiPasses = new HashMap<>();

    public void register(SkiPass pass){
        long id = pass.getId();
           if(skiPasses.containsKey(id) == false ){
               skiPasses.put(id,pass);
        }
    }

    public SkiPass findById(long id){
        return skiPasses.get(id);
    }

    public Collection<SkiPass> getAllPasses(){
        return skiPasses.values();
    }

    public int size(){
        return skiPasses.size();
    }
}
