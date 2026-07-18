public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount){
        super(amount);
    }
    public void pay(){
        System.out.printf("Thanh toán bằng thẻ tín dụng: %.2f\n ", amount);
    }
    public void refund(){
        System.out.printf("Hoàn trả vào thẻ tín dụng: %.2f\n", amount);
        System.out.println();
    }
}
