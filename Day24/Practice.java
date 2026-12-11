interface Printer {
    String company = "TechWorld";

    void print();
    void scan();
}

class OfficePrinter implements Printer {
    public void print() {
        System.out.println("Printing document");
    }

    public void scan() {
        System.out.println("Scanning document");
    }
}

public class Practice {
    public static void main(String[] args) {
        Printer printer = new OfficePrinter();

        printer.print();
        printer.scan();
        System.out.println(Printer.company);
    }
}
