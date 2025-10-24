package org.design.questions.foodordering.approach1.payment;

public class UpiPaymentStrategy implements PaymentStrategy {
    private final String toUpiId;

    public UpiPaymentStrategy(String toUpiId) {
        this.toUpiId = toUpiId;
    }

    @Override
    public void pay(Payment payment) throws PaymentException {
        System.out.println("Initiating Upi Payment to: " + toUpiId);
        if(Math.random() > 0.8) {
            throw new PaymentException();
        }
    }
}
