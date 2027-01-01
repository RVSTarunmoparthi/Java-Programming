package oop;

public class EncapsulationExample {
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary > 10000) {
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        EncapsulationExample employee = new EncapsulationExample();
        employee.setSalary(15000);
        employee.setSalary(8000);
        System.out.println(employee.getSalary()); // 15000
    }
}
