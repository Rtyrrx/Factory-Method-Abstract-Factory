package AbstractFactory;

public class Main {
    public static void main(String[] args) {
        DeviceFactory appleFactory = new AppleFactory();
        DeviceFactory samsungFactory = new SamsungFactory();
        DeviceFactory xiaomiFactory = new XiaomiFactory();

        System.out.println("------------------------------------");

        Phone iphone = appleFactory.createPhone();
        Tablet ipad = appleFactory.createTablet();

        iphone.call();
        ipad.browse();

        System.out.println("------------------------------------");

        Phone galaxy = samsungFactory.createPhone();
        Tablet galaxyTab = samsungFactory.createTablet();

        galaxy.call();
        galaxyTab.browse();

        System.out.println("------------------------------------");

        Phone xiaomi = xiaomiFactory.createPhone();
        Tablet xiaomiTab = xiaomiFactory.createTablet();

        xiaomi.call();
        xiaomiTab.browse();

        System.out.println("------------------------------------");
    }
}