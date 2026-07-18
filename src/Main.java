public class Main {
    public static void main(String[] args) {
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(200);
        payments[1] = new CreditCardPayment(282);
        payments[2] = new EWalletPayment(368);

        for (Payment p : payments) {
            p.printAmount();
            p.pay();
            if (p instanceof Refundable) {
                ((Refundable) p).refund();
            }
        }
    }
}