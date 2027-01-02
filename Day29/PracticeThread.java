class PracticeThread1 extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("hi");
        }
    }
}

class PracticeThread2 extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("hello");
        }
    }
}

public class PracticeThread {
    public static void main(String[] args) {
        PracticeThread1 first = new PracticeThread1();
        PracticeThread2 second = new PracticeThread2();

        first.start();
        second.start();
    }
}
