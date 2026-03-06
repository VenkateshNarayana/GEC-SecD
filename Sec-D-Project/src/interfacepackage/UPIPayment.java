package interfacepackage;

public class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.printf("\nPayment of Rs. %.2f is made through UPI.", amount);
    }

}
