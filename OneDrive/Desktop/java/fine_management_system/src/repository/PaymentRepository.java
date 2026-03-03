package repository;

import java.util.ArrayList;
import java.util.List;
import model.Payment;

public class PaymentRepository {
    private List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment p) { payments.add(p); }

    public void updatePayment(int id, Payment newPayment) {
        for(int i = 0; i < payments.size(); i++) {
            if(payments.get(i).getPaymentId() == id) {
                payments.set(i, newPayment);
                return;
            }
        }
        System.out.println("Payment not found!");
    }

    public void deletePayment(int id) {
        payments.removeIf(p -> p.getPaymentId() == id);
    }

    public List<Payment> getAllPayments() { return payments; }

    public List<Payment> getPaymentsByStudent(int studentId) {
        List<Payment> result = new ArrayList<>();
        for(Payment p : payments) {
            if(p.getStudentId() == studentId) result.add(p);
        }
        return result;
    }

    public List<Payment> getPaymentsByFineType(String fineType) {
        List<Payment> result = new ArrayList<>();
        for(Payment p : payments) {
            if(p.getFineType().equalsIgnoreCase(fineType)) result.add(p);
        }
        return result;
    }
}