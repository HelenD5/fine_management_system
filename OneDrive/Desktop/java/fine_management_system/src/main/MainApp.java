package main;

import java.util.Scanner;
import java.time.LocalDate;
import model.*;
import repository.PaymentRepository;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        PaymentRepository repo = new PaymentRepository();

        while(true) {
            System.out.println("\n=== Student Fine Management System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                System.out.print("Enter username: ");
                String uname = sc.nextLine().trim();
                System.out.print("Enter password: ");
                String pass = sc.nextLine().trim();
                System.out.print("Enter role (Admin/Cashier/Student): ");
                String role = sc.nextLine().trim();

                if(role.equalsIgnoreCase("Student")) {
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();

                    auth.registerStudent(uname, pass, name, course);
                } else {
                    auth.register(uname, pass, role);
                }

            } else if(choice == 2) {
                System.out.print("Enter username: ");
                String uname = sc.nextLine().trim();
                System.out.print("Enter password: ");
                String pass = sc.nextLine().trim();
                User loggedIn = auth.login(uname, pass);

                if(loggedIn != null) {
                    showMenu(loggedIn, sc, repo);
                }

            } else if(choice == 3) {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }

    private static void showMenu(User user, Scanner sc, PaymentRepository repo) {
        boolean exit = false;

        while(!exit) {
            switch(user.getRole()) {
                case "Admin":
                    System.out.println("\n--- Admin Menu ---");
                    System.out.println("1. View All Payments");
                    System.out.println("2. Add Payment");
                    System.out.println("3. Update Payment");
                    System.out.println("4. Delete Payment");
                    System.out.println("5. Exit");
                    System.out.println("6. View Payments by Fine Type");
                    System.out.println("7. View Payments by Student ID");
                    System.out.print("Enter choice: ");
                    int adminChoice = sc.nextInt();
                    sc.nextLine();

                    Admin admin = (Admin) user;

                    switch(adminChoice) {
                        case 1:
                            admin.viewAllPayments(repo);
                            break;
                        case 2:
                            System.out.print("Enter Payment ID: ");
                            int pid = sc.nextInt();
                            System.out.print("Enter Student ID: ");
                            int sid = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Fine Type: ");
                            String fine = sc.nextLine();
                            System.out.print("Enter Amount: ");
                            double amt = sc.nextDouble();
                            sc.nextLine();
                            Payment p = new Payment(pid, sid, fine, amt, LocalDate.now());
                            admin.addPayment(repo, p);
                            break;
                        case 3:
                        	System.out.print("Enter Payment ID to update: ");
                        	int upid = sc.nextInt();
                        	System.out.print("Enter new Student ID: ");
                        	int newSid = sc.nextInt();
                        	sc.nextLine();
                        	System.out.print("Enter new Fine Type: ");
                        	String newFine = sc.nextLine();
                        	System.out.print("Enter new Amount: ");
                        	double newAmt = sc.nextDouble();
                        	sc.nextLine();

                        	Payment newP = new Payment(upid, newSid, newFine, newAmt, LocalDate.now());
                        	admin.updatePayment(repo, upid, newP);
                        	break;
                        case 4:
                            System.out.print("Enter Payment ID to delete: ");
                            int delid = sc.nextInt();
                            admin.deletePayment(repo, delid);
                            break;
                        case 5:
                            exit = true;
                            break;
                        case 6:
                            System.out.print("Enter fine type: ");
                            String type = sc.nextLine();
                            repo.getPaymentsByFineType(type).forEach(System.out::println);
                            break;
                        case 7:
                            System.out.print("Enter student ID: ");
                            int sidSearch = sc.nextInt();
                            sc.nextLine();
                            repo.getPaymentsByStudent(sidSearch).forEach(System.out::println);
                            break;
                    }
                    break;

                case "Cashier":
                    System.out.println("\n--- Cashier Menu ---");
                    System.out.println("1. Add Payment");
                    System.out.println("2. Update Payment");
                    System.out.println("3. Delete Payment");
                    System.out.println("4. Exit");
                    System.out.print("Enter choice: ");
                    int cashierChoice = sc.nextInt();
                    sc.nextLine();

                    Cashier cashier = (Cashier) user;

                    switch(cashierChoice) {
                        case 1:
                            System.out.print("Enter Payment ID: ");
                            int pid = sc.nextInt();
                            System.out.print("Enter Student ID: ");
                            int sid = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Fine Type: ");
                            String fine = sc.nextLine();
                            System.out.print("Enter Amount: ");
                            double amt = sc.nextDouble();
                            sc.nextLine();
                            Payment p = new Payment(pid, sid, fine, amt, LocalDate.now());
                            cashier.addPayment(repo, p);
                            break;
                        case 2:
                        	System.out.print("Enter Payment ID to update: ");
                        	int upid = sc.nextInt();
                        	System.out.print("Enter new Student ID: ");
                        	int newSid = sc.nextInt();
                        	sc.nextLine();
                        	System.out.print("Enter new Fine Type: ");
                        	String newFine = sc.nextLine();
                        	System.out.print("Enter new Amount: ");
                        	double newAmt = sc.nextDouble();
                        	sc.nextLine();

                        	Payment newP = new Payment(upid, newSid, newFine, newAmt, LocalDate.now());
                        	cashier.updatePayment(repo, upid, newP);
                        	break;
                        case 3:
                            System.out.print("Enter Payment ID to delete: ");
                            int delid = sc.nextInt();
                            cashier.deletePayment(repo, delid);
                            break;
                        case 4:
                            exit = true;
                            break;
                    }
                    break;

                case "Student":
                    System.out.println("\n--- Student Menu ---");
                    System.out.println("1. View Profile");
                    System.out.println("2. Edit Profile");
                    System.out.println("3. View Transactions");
                    System.out.println("4. View Balance");
                    System.out.println("5. Exit");
                    System.out.print("Enter choice: ");
                    int studentChoice = sc.nextInt();
                    sc.nextLine();

                    Student student = (Student) user;

                    switch(studentChoice) {
                        case 1:
                            student.viewProfile();
                            break;
                        case 2:
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();
                            System.out.print("Enter new course: ");
                            String newCourse = sc.nextLine();
                            student.editProfile(newName, newCourse);
                            break;
                        case 3:
                            student.viewTransactions(repo);
                            break;
                        case 4:
                            student.viewBalance(repo);
                            break;
                        case 5:
                            exit = true;
                            break;
                    }
                    break;
            }
        }
    }
}