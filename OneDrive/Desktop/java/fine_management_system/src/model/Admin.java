package model;

import repository.PaymentRepository;

public class Admin extends User {
    public Admin(int id, String username, String password) {
        super(id, username, password, "Admin");
    }

    public void viewAllPayments(PaymentRepository repo) {
        repo.getAllPayments().forEach(System.out::println);
    }

    public void addPayment(PaymentRepository repo, Payment p) {
        repo.addPayment(p);
        System.out.println("Payment added.");
    }

    public void updatePayment(PaymentRepository repo, int id, Payment newPayment) {
        repo.updatePayment(id, newPayment);
        System.out.println("Payment updated.");
    }

    public void deletePayment(PaymentRepository repo, int id) {
        repo.deletePayment(id);
        System.out.println("Payment deleted.");
    }
}