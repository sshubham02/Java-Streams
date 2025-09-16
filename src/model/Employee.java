package model;

public class Employee {
    String id;   // Alphanumeric ID
    String name;
    String department;
    int salary;

    public Employee(String id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{id='%s', name='%s', dept='%s', salary=%d}",
                id, name, department, salary);
    }
}
