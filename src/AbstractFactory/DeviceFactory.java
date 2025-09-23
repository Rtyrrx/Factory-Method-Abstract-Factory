package AbstractFactory;

public interface DeviceFactory {
    Phone createPhone();

    Tablet createTablet();
}