public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Thanh toán qua ví điện tử: " + amount);
    }

    public void refund() {
        System.out.println("Hoàn tiền vào ví điện tử: " + amount);
    }
}
