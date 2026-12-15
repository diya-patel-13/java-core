package oop.object_clone.deepClone;

public class Country implements Cloneable{
    String name;

    Country(String name)
    {
        this.name = name;
    }

    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}
