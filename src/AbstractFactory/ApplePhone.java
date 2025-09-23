package AbstractFactory;

public class ApplePhone implements Phone {
    @Override
    public void call() {
        System.out.println("Calling from an iPhone");
    }
}