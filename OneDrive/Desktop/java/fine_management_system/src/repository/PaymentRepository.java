package repository;

import java.util.ArrayList;
import java.util.List;
import model.Payment;

public class PaymentRepository {
    private List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment p) {
        payments.add(p);
    }

    public void updatePayment(int paymentId, Payment newPayment) {
        for(int i=0; i<payments.size(); i++) {
            if(payments.get(i).getPaymentId() == paymentId) {
                payments.set(i, newPayment);
                System.out.println("Payment updated.");
                return;
            }
        }
        System.out.println("Payment not found.");
    }

    public void deletePayment(int paymentId) {
        payments.removeIf(p -> p.getPaymentId() == paymentId);
        System.out.println("Payment deleted.");
    }

    public List<Payment> getAllPayments() {
        return payments;
    }

    public List<Payment> getPaymentsByFineType(String fineType) {
        List<Payment> result = new ArrayList<>();
        for(Payment p : payments) {
            if(p.getFineType().equalsIgnoreCase(fineType)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Payment> getPaymentsByStudent(int studentId) {
        List<Payment> result = new ArrayList<>();
        for(Payment p : payments) {
            if(p.getStudentId() == studentId) {
                result.add(p);
            }
        }
        return result;
    }

    // ✅ Collective fund balance
    public double getTotalFundBalance() {
        double total = 0.0;
        for(Payment p : payments) {
            total += p.getAmount();
        }
        return total;
    }
}