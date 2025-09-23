package AbstractFactory;

public class SamsungTablet implements Tablet {
    @Override
    public void browse() {
        System.out.println("Browsing on a Samsung Galaxy Tab");
    }
}