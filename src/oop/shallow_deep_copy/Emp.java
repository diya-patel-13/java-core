package oop.shallow_deep_copy;

public class Emp implements Cloneable{
    String name;
    Addresss addresss;

    Emp(String name, Addresss addresss)
    {
        this.name = name;
        this.addresss = addresss;
    }

    public Object ShallowCopy() throws CloneNotSupportedException
    {
        return (Emp) super.clone();
    }

    public Object DeepCopy() throws CloneNotSupportedException
    {
        Emp emp1 = (Emp) super.clone();
        emp1.addresss = new Addresss(addresss.city);
        return emp1;
    }
}