
package employee;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository repository =
            new EmployeeRepository();

    // Add employee
    public void addEmployee(Employee employee) {

        // if (searchEmployee(employee.getId()) != null) {
        //     System.out.println("Employee ID already exists.");
        //     return;
        // }

        repository.save(employee);
        System.out.println("Employee added successfully.");
    }

    // Display all employees
    public void displayEmployees() {

        List<Employee> employees = repository.findAll();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    // Search employee
    public Employee searchEmployee(int id) {
        return repository.findById(id);
    }

    // Update salary
    public boolean updateSalary(int id, double newSalary) {

    if (newSalary <= 0 || Double.isNaN(newSalary)
            || Double.isInfinite(newSalary)) {
        return false;
    }

    Employee employee = searchEmployee(id);

    if (employee == null) {
        return false;
    }

    employee.setSalary(newSalary);
    return true;
}

    // Delete employee
    public boolean deleteEmployee(int id) {
        return repository.delete(id);
    }

    // Calculate annual salary
    public double calculateAnnualSalary(int id) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            return -1;
        }

        return employee.getSalary() * 10;
    }

    // Calculate 10% bonus
    public double calculateBonus(int id) {

        Employee employee = searchEmployee(id);

        if (employee == null) {
            return -1;
        }

        return employee.getSalary() * 0.20;
    }
}
