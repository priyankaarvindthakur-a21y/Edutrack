package com.first;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EduTrackManager manager = new EduTrackManager();

        System.out.println("================================");
        System.out.println("       WELCOME TO EDUTRACK");
        System.out.println(" Student Education Tracking System");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    manager.addStudent(sc);
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    manager.searchStudent(sc);
                    break;

                case 4:
                    manager.updateStudent(sc);
                    break;

                case 5:
                    manager.deleteStudent(sc);
                    break;

                case 6:
                    System.out.println("Thank You for Using EduTrack!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}