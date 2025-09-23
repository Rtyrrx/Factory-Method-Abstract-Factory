package FactoryMethod;

public class Main {
    public static void main(String[] args) {
        System.out.println("------------------------------");

        DeviceFactory smartphoneFactory = new SmartphoneFactory();
        smartphoneFactory.planUsage();

        System.out.println("------------------------------");

        DeviceFactory laptopFactory = new LaptopFactory();
        laptopFactory.planUsage();

        System.out.println("------------------------------");

        DeviceFactory tabletFactory = new TabletFactory();
        tabletFactory.planUsage();

        System.out.println("------------------------------");
    }
}