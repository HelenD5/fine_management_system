package model;

import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private int studentId;
    private String fineType;
    private double amount;
    private LocalDate date;

    public Payment(int paymentId, int studentId, String fineType, double amount, LocalDate date) {
        this.paymentId = paymentId;
        this.studentId = studentId;
        this.fineType = fineType;
        this.amount = amount;
        this.date = date;
    }

    public int getPaymentId() { return paymentId; }
    public int getStudentId() { return studentId; }
    public String getFineType() { return fineType; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId + ", Student ID: " + studentId +
               ", Fine: " + fineType + ", Amount: " + amount + ", Date: " + date;
    }
}