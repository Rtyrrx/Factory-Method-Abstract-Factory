# Report: Implementation of Factory Method Pattern in Java (Devices Example)

## 1. Introduction
The **Factory Method Pattern** is a **creational design pattern** that provides an interface for creating objects but allows subclasses to determine which class to instantiate. This pattern promotes **loose coupling** and follows the **Open/Closed Principle**, making it easy to extend without modifying existing code.

In this project, we demonstrate the Factory Method Pattern using **devices** as products. The product types include **Laptop** and **Smartphone**, and each has a corresponding factory class responsible for creating it.

---

## 2. Objectives
- To understand and implement the **Factory Method design pattern** in Java.  
- To encapsulate object creation logic in a reusable, maintainable way.  
- To make the system **extensible**, allowing new product types without changing client code.  

---

## 3. System Design

### 3.1 Product Interface
```java
public interface Device {
    void use();
}
Device is the product interface that defines a method use().

All concrete devices (Laptop, Smartphone) implement this interface.

## 3.2 Concrete Products
java
Copy code
public class Laptop implements Device {
    @Override
    public void use() {
        System.out.println("Using a Laptop");
    }
}

public class Smartphone implements Device {
    @Override
    public void use() {
        System.out.println("Using a Smartphone");
    }
}
Laptop and Smartphone are concrete products implementing Device.

Each product provides its own implementation of the use() method.

## 3.3 Creator (Abstract Factory)
java
Copy code
public abstract class DeviceFactory {
    public abstract Device createDevice();

    public void planUsage() {
        Device device = createDevice();
        device.use();
    }
}
DeviceFactory is the abstract creator class.

It declares the factory method createDevice() and a template method planUsage() which calls the factory method and performs operations on the product.

## 3.4 Concrete Factories
java
Copy code
public class LaptopFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        return new Laptop();
    }
}

public class SmartphoneFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        return new Smartphone();
    }
}
Concrete factories override createDevice() to instantiate the corresponding product.

## 3.5 Client Code
java
Copy code
public class Main {
    public static void main(String[] args) {
        DeviceFactory laptopFactory = new LaptopFactory();
        laptopFactory.planUsage();  // Output: Using a Laptop

        DeviceFactory smartphoneFactory = new SmartphoneFactory();
        smartphoneFactory.planUsage(); // Output: Using a Smartphone
    }
}
The client interacts only with the abstract factory and product interface, not with concrete classes.

## 4. Program Execution
## 4.1 Compilation
bash
Copy code
javac FactoryMethod/*.java
## 4.2 Run
bash
Copy code
java FactoryMethod.Main
## 4.3 Output
css
Copy code
Using a Laptop 💻
Using a Smartphone 📱
The program successfully demonstrates the creation and use of different products using the Factory Method Pattern.

## 5. Advantages of Factory Method Pattern
Encapsulation of object creation: Client code doesn’t need to know the exact class being instantiated.

Extensibility: New products can be added without modifying existing client code.

Single Responsibility: Factories handle object creation, products handle their own behavior.

Flexibility: The pattern allows different factories to produce different variations of a product.

## 6. Conclusion
The project successfully implements the Factory Method Pattern in Java using a device-based example. The design demonstrates:

Proper separation of object creation from object usage.

Ability to extend the system by simply adding new devices and factories.

Clear and maintainable code structure following object-oriented principles.

This project provides a foundation for understanding creational design patterns and their practical use in Java applications.
