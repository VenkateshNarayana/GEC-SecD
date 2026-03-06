package interfacepackage;

public class TestInterfacePayment {
    public static void main(String[] args) {
        Payment payment = new UPIPayment();
        payment.pay(500.00);
    }
}
