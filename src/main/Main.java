
package main;

import java.util.Scanner;
import dao.UserDAO;
import dao.ExamDAO;
import model.User;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        ExamDAO examDAO = new ExamDAO();

        while (true) {

            System.out.println("\n===== ONLINE EXAMINATION SYSTEM =====");
            System.out.println("1. Student Registration");
            System.out.println("2. Login");
            System.out.println("3. Add Exam");
            System.out.println("4. View Exams");
            System.out.println("5. Delete Exam");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    if (userDAO.register(name, email, password)) {
                        System.out.println("Registration successful!");
                    } else {
                        System.out.println("Registration failed!");
                    }
                    break;

                case 2:
                    System.out.print("Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Password: ");
                    String loginPassword = sc.nextLine();

                    User user = userDAO.login(loginEmail, loginPassword);

                    if (user != null) {
                        System.out.println("Welcome, " + user.getName());
                        System.out.println("Role: " + user.getRole());
                    } else {
                        System.out.println("Invalid login!");
                    }
                    break;

                case 3:
                    System.out.print("Exam name: ");
                    String examName = sc.nextLine();

                    System.out.print("Duration in minutes: ");
                    int duration = Integer.parseInt(sc.nextLine());

                    System.out.print("Total questions: ");
                    int totalQuestions = Integer.parseInt(sc.nextLine());

                    examDAO.addExam(examName, duration, totalQuestions);
                    break;

                case 4:
                    examDAO.viewExams();
                    break;

                case 5:
                    System.out.print("Enter exam ID: ");
                    int examId = Integer.parseInt(sc.nextLine());

                    examDAO.deleteExam(examId);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
