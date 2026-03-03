package model;

import repository.PaymentRepository;

public class Student extends User {
    private String name;
    private String course;

    public Student(int userId, String username, String password, String name, String course) {
        super(userId, username, password, "Student");
        this.name = name;
        this.course = course;
    }

    public void viewProfile() {
        System.out.println("Name: " + name + ", Course: " + course);
    }

    public void editProfile(String newName, String newCourse) {
        this.name = newName;
        this.course = newCourse;
        System.out.println("Profile updated.");
    }

    // ✅ Personal transactions only
    public void viewTransactions(PaymentRepository repo) {
        repo.getPaymentsByStudent(this.userId).forEach(System.out::println);
    }

    // ✅ Collective balance (same for all students)
    public void viewBalance(PaymentRepository repo) {
        System.out.println("Current Fund Balance: " + repo.getTotalFundBalance());
    }
}