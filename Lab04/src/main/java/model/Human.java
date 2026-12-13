package model;

import java.io.Serializable;
import java.util.Objects;

public class Human implements Serializable {
    private final long id;
    private static final long serialVersionUID = 1L;

    public Human(long id){
        this.id = id;
    }

    public long getId(){
        return id;
    }

    @Override
    public boolean equals(Object otherObject){
        if (this == otherObject) return true;
        if (otherObject == null) return false;
        if (getClass() != otherObject.getClass()) return false;
        Human h = (Human)otherObject;
        return this.id == h.id;
    }

    @Override
    public int hashCode(){

        return Objects.hash(id);
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + " ID: " + this.id;
    }
}
