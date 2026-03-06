package inheritance;

public class Employee {
    protected String empName;
    protected int empId;
    protected float empSalary;

    public void work() {
        System.out.println("\nEmployee is working very hard!!!!");
    }

    public void employeeDetails() {
        System.out.println("\nEmpId:" + empId + " Empname:" + empName);
        System.out.println("Salary:" + empSalary);
    }

    public void employeeDetails(String companyName) {
        System.out.println("Welcome Mr/Mrs. " + empName + " to " + companyName + " company");
        System.out.println("We are glad to have you as our employee.");
        System.out.println("Your employee id is " + empId);
    }
}
