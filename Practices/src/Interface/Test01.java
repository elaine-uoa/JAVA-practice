package Interface;

public class Test01 {
    public static void main(String[] args) {
        Computer computer = new Computer();
        computer.connect(new Harddrive());
        computer.connect(new Harddrive());
    }
}
