package oop.object_clone.deepClone;

public class Address implements Cloneable{
    String city;
    Country country;

    Address(String city, Country country)
    {
        this.city = city;
        this.country = country;
    }

    public Object clone() throws CloneNotSupportedException{
        Address a = (Address) super.clone();
        a.country = (Country) country.clone();

        return a;
    }
}