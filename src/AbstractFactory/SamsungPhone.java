package AbstractFactory;

public class SamsungPhone implements Phone {
    @Override
    public void call() {
        System.out.println("Calling from a Samsung Galaxy");
    }
}