package Interface;

public class Printer implements Usb{
    @Override
    public void read() {
        System.out.println("Printer reads...");
    }

    @Override
    public void write() {
        System.out.println("Printer writes...");
    }
}
