package model;

import repository.PaymentRepository;

public class Student extends User {
    private String name;
    private String course;
    private double balance;

    public Student(int id, String username, String password, String name, String course, double balance) {
        super(id, username, password, "Student");
        this.name = name;
        this.course = course;
        this.balance = balance;
    }

    public void viewProfile() {
        System.out.println("Name: " + name + ", Course: " + course + ", Balance: " + balance);
    }

    public void editProfile(String newName, String newCourse) {
        this.name = newName;
        this.course = newCourse;
        System.out.println("Profile updated.");
    }

    public void viewTransactions(PaymentRepository repo) {
        repo.getPaymentsByStudent(this.userId).forEach(System.out::println);
    }

    public void viewBalance() {
        System.out.println("Current Balance: " + balance);
    }
    
    public void payFine(PaymentRepository repo, int paymentId, double amount) {
        // Find payment by ID
        for(Payment p : repo.getAllPayments()) {
            if(p.getPaymentId() == paymentId && p.getStudentId() == this.userId) {
                if(balance >= amount) {
                    balance -= amount;
                    System.out.println("Fine of " + amount + " paid successfully!");
                } else {
                    System.out.println("Insufficient balance to pay fine.");
                }
                return;
            }
        }
        System.out.println("Payment record not found for this student.");
    }
}