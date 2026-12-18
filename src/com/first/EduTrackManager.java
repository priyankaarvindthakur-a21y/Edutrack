package com.first;


import java.util.ArrayList;
import java.util.Scanner;

public class EduTrackManager {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks (0-100): ");
        double marks = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Attendance (0-100): ");
        double attendance = Double.parseDouble(sc.nextLine());

        if (marks < 0 || marks > 100 ||
            attendance < 0 || attendance > 100) {
            System.out.println("Invalid marks or attendance!");
            return;
        }

        Student s = new Student(id, name, course, marks, attendance);

        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        for (Student s : students) {
            displayStudent(s);
        }
    }

    // Search Student
    public void searchStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student s = findStudent(id);

        if (s != null) {
            displayStudent(s);
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Update Student
    public void updateStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student s = findStudent(id);

        if (s != null) {

            System.out.print("Enter New Name: ");
            s.setName(sc.nextLine());

            System.out.print("Enter New Course: ");
            s.setCourse(sc.nextLine());

            System.out.print("Enter New Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            System.out.print("Enter New Attendance: ");
            double attendance = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100 ||
                attendance < 0 || attendance > 100) {
                System.out.println("Invalid marks or attendance!");
                return;
            }

            s.setMarks(marks);
            s.setAttendance(attendance);

            System.out.println("Student Updated Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Delete Student
    public void deleteStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student s = findStudent(id);

        if (s != null) {
            students.remove(s);
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Find Student by ID
    private Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Display Student Details
    private void displayStudent(Student s) {

        System.out.println("\n----- Student Details -----");
        System.out.println("ID         : " + s.getId());
        System.out.println("Name       : " + s.getName());
        System.out.println("Course     : " + s.getCourse());
        System.out.println("Marks      : " + s.getMarks());
        System.out.println("Attendance : " + s.getAttendance() + "%");
        System.out.println("Grade      : " + s.getGrade());
        System.out.println("---------------------------");
    }
}
