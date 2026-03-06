package inheritance;

public class Manager extends Employee {
    String designation;

    @Override
    public void work() {
        System.out.println("\n" + designation + " is enjoying!!!");
    }

    @Override
    public void employeeDetails(String companyName) {
        super.employeeDetails(companyName);
        System.out.println("You have been designated as " + designation);
    }

}
