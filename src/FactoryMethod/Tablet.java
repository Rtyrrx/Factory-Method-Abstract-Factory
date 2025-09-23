package FactoryMethod;

public class Tablet implements Device {
    @Override
    public void use() {
        System.out.println("Using a Tablet");
    }
}
