public class NewPracticeExample {
    public static void main(String[] args) {
        Student student = new Student("Aman", 101);
        student.study();

        Calculator calculator = new Calculator();
        System.out.println("Sum: " + calculator.add(10, 5));
        System.out.println("Difference: " + calculator.subtract(10, 5));

        Person person = new Student("Riya", 102);
        person.introduce();
    }
}

class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void introduce() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    private int rollNumber;

    public Student(String name, int rollNumber) {
        super(name);
        this.rollNumber = rollNumber;
    }

    public void study() {
        System.out.println(getName() + " is studying. Roll number: " + rollNumber);
    }

    @Override
    public void introduce() {
        System.out.println("Student " + getName() + " has roll number " + rollNumber);
    }
}

class Calculator {
    public int add(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public int subtract(int firstNumber, int secondNumber) {
        return firstNumber - secondNumber;
    }
}
