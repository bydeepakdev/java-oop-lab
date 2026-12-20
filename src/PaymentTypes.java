public class PaymentTypes {

    private Payment payment;

    public PaymentTypes(Payment payment){
        this.payment = payment;
    }
    public void payments(){

        payment.pay();
    }


}
