package AbstractFactory;

public class XiaomiFactory implements DeviceFactory {
    @Override
    public Phone createPhone() {
        return new XiaomiPhone();
    }

    @Override
    public Tablet createTablet() {
        return new XiaomiTablet();
    }
}