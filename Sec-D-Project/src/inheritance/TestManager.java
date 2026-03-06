package inheritance;

public class TestManager {
    public static void main(String[] args) {
        Employee empObj1 = new Employee();
        empObj1.empId = 1001;
        empObj1.empName = "Gagan";
        empObj1.empSalary = 35000.50f;
        empObj1.employeeDetails();

        Manager mgrObj1 = new Manager();
        mgrObj1.empId = 1002;
        mgrObj1.empName = "Ratanlal Sharma";
        mgrObj1.empSalary = 500000.00f;
        mgrObj1.designation = "Sr Manager";
        mgrObj1.employeeDetails("Aditya Birla");
        // mgrObj1.work();
    }
}
