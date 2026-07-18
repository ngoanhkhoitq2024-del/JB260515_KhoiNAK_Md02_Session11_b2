public class CashPayment extends Payment {
    public  CashPayment(double amount) {
        super(amount);
    }
    public void pay() {
        System.out.printf("Thanh toán tiền mặt: %.2f\n", amount);
        System.out.println();
    }
}
