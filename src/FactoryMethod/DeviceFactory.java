package FactoryMethod;

public abstract class DeviceFactory {
    public abstract Device createDevice();

    public void planUsage() {
        Device device = createDevice();
        device.use();
    }
}