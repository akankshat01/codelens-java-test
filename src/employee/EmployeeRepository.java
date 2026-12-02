
package employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    // Save employee
    public void save(Employee employee) {
        employees.add(employee);
    }

    // Retrieve all employees
    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    // Find employee by ID
    public Employee findById(int id) {

        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }

    // Delete employee
    public boolean delete(int id) {

        Employee employee = findById(id);

        if (employee == null) {
            return false;
        }

        employees.remove(employee);
        return true;
    }
}
