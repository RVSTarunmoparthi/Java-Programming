package oop;

public class ConstructorExample {
    private final String name;
    private final int salary;

    public ConstructorExample() {
        this("Unknown", 0);
    }

    public ConstructorExample(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public static void main(String[] args) {
        ConstructorExample employee = new ConstructorExample("David", 25000);
        System.out.println(employee.name + " - " + employee.salary);
    }
}
