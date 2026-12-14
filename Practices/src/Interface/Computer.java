package Interface;

public class Computer {
    public void connect(Usb usb) {
        usb.read();
        usb.write();
    }
}
