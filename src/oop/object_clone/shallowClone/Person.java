package oop.object_clone.shallowClone;

class Person implements Cloneable
{
    int id;
    String name;

    Person(int id,String name)
    {
        this.name = name;
        this.id = id;
    }

    @Override
    public Object clone() throws CloneNotSupportedException
    {
        return super.clone();
    }
}