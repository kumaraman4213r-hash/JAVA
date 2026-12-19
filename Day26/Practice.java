class Parent {
    void display() {
        System.out.println("Parent class");
    }
}

public class Practice extends Parent {
    @Override
    void display() {
        System.out.println("Practice class");
    }

    public static void main(String[] args) {
        Practice obj = new Practice();
        obj.display();
    }
}
