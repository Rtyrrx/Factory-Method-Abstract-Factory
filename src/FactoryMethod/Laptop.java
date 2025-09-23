package FactoryMethod;

public class Laptop implements Device {
    @Override
    public void use() {
        System.out.println("Using a Laptop");
    }
}