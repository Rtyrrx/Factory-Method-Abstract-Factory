package AbstractFactory;

public class XiaomiPhone implements Phone {
    @Override
    public void call() {
        System.out.println("Calling from a Xiaomi phone");
    }
}
