package Interface;

public class Harddrive implements Usb{
    @Override
    public void read() {
        System.out.println("Harddrive reads...");
    }

    @Override
    public void write() {
        System.out.println("Harddrive writes...");
    }
}
