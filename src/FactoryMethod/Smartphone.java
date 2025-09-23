package FactoryMethod;

public class Smartphone implements Device {
    @Override
    public void use() {
        System.out.println("Using a Smartphone");
    }
}