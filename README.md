# Factory Method Pattern – Devices Example

This project demonstrates the **Factory Method design pattern** in Java using devices like **Laptop** and **Smartphone** as products. It shows how to encapsulate object creation and make the system easily extendable.

---

## Table of Contents
- [Overview](#overview)  
- [Project Structure](#project-structure)  
- [How It Works](#how-it-works)  
- [Usage](#usage)  

---

## Overview
The **Factory Method Pattern** defines an interface for creating an object but lets subclasses decide which class to instantiate. This allows for:
- Encapsulation of object creation  
- Flexibility to add new products without changing client code  
- Cleaner and more maintainable code  

In this project:
- `Device` is the product interface.  
- `Laptop` and `Smartphone` are concrete products.  
- `DeviceFactory` is the abstract factory (creator).  
- `LaptopFactory` and `SmartphoneFactory` are concrete factories.  

---

## Project Structure
FactoryMethod/
│
├── Device.java # Product interface
├── Laptop.java # Concrete Product
├── Smartphone.java # Concrete Product
├── DeviceFactory.java # Creator (Abstract Factory)
├── LaptopFactory.java # Concrete Creator
├── SmartphoneFactory.java# Concrete Creator
└── Main.java # Client code

---

## How It Works
1. The client (`Main.java`) calls a factory (`LaptopFactory` or `SmartphoneFactory`).  
2. The factory uses the **factory method** (`createDevice()`) to instantiate the concrete product.  
3. The client uses the product (`Device.use()`) **without knowing the exact class**.  

Example output:
Using a Laptop 💻
Using a Smartphone 📱
