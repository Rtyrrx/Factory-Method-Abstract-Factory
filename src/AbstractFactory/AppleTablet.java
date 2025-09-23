package AbstractFactory;

public class AppleTablet implements Tablet {
    @Override
    public void browse() {
        System.out.println("Browsing on an iPad");
    }
}