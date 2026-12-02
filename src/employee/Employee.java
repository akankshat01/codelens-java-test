
package employee;

public class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {

        if (id <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }

        if (salary <= 0 || Double.isNaN(salary) || Double.isInfinite(salary)) {
            throw new IllegalArgumentException("Salary must be a valid positive amount.");
        }

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {

        if (salary <= 0 || Double.isNaN(salary) || Double.isInfinite(salary)) {
            throw new IllegalArgumentException("Salary must be positive.");
        }

        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + id
                + ", Name: " + name
                + ", Department: " + department
                + ", Salary: " + salary;
    }
}
