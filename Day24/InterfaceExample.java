interface Printer {
    void print();
    void scan();
}

class OfficePrinter implements Printer {
    @Override
    public void print() {
        System.out.println("Printing document");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Printer printer = new OfficePrinter();

        printer.print();
        printer.scan();
    }
}
