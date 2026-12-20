public class main {

    public static void main(String[] args) {
        System.out.println("hi this is it !!!!");


        Payment payment = new CardPayment();
        PaymentTypes paymentTypes = new PaymentTypes(payment);


        paymentTypes.payments();;

    }


}
