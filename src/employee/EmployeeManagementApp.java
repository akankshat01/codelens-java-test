
package employee;

import java.util.Scanner;

public class EmployeeManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

      int choice = -1;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Calculate Annual Salary");
            System.out.println("7. Calculate Bonus");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

           try {
               choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                 System.out.println("Invalid input! Please enter a number.");
                 sc.nextLine();
                 continue;
            }
            switch (choice) {

            case 1:
                try {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee employee = new Employee(id, name, department, salary);
                    service.addEmployee(employee);

                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input. Please enter the correct data type.");
                    sc.nextLine();

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

                case 2:
                    service.displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    Employee employee = service.searchEmployee(sc.nextInt());

                    if (employee != null) {
                        System.out.println(employee);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    if (service.updateSalary(updateId, newSalary)) {
                        System.out.println("Salary updated successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");

                    if (service.deleteEmployee(sc.nextInt())) {
                        System.out.println("Employee deleted successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Employee ID: ");
                    double annualSalary =
                            service.calculateAnnualSalary(sc.nextInt());

                    if (annualSalary >= 0) {
                        System.out.println("Annual Salary: " + annualSalary);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    double bonus = service.calculateBonus(sc.nextInt());

                    if (bonus >= 0) {
                        System.out.println("Bonus: " + bonus);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using the application.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
    public static boolean isSameDepartment(String department) {
    return department == "IT"; // Intentional bug
}
}
