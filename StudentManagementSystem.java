package org.example;


import java.util.*;

public class StudentManagementSystem {

    // ArrayList to store student records
    private static final List<Student> students = new ArrayList<>();

    // HashMap for student ID -> Student
    private static final Map<Integer, Student> studentMap = new HashMap<>();

    // LinkedHashMap maintains insertion order
    private static final Map<Integer, Student> linkedStudentMap =
            new LinkedHashMap<>();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    removeStudent();
                    break;

                case 6:
                    displayStudentsByDepartment();
                    break;

                case 7:
                    displayTopStudent();
                    break;

                case 8:
                    displayStudentMap();
                    break;

                case 9:
                    searchStudentUsingMap();
                    break;

                case 10:
                    displayStudentsUsingLinkedHashMap();
                    break;

                case 0:
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // ---------------------------------------------------------
    // MENU
    // ---------------------------------------------------------

    private static void displayMenu() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Remove Student");
        System.out.println("6. Display Students by Department");
        System.out.println("7. Display Top Student");
        System.out.println("8. Display Student Map (HashMap)");
        System.out.println("9. Search Student Using Map");
        System.out.println("10. Display Students Using LinkedHashMap");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    // ---------------------------------------------------------
    // 1. ADD STUDENT
    // ---------------------------------------------------------

    private static void addStudent() {

        System.out.println();
        System.out.println("--------- ADD STUDENT ---------");

        int id = readInteger("Enter Student ID: ");

        if (id <= 0) {
            System.out.println("Invalid Student ID.");
            return;
        }

        if (studentMap.containsKey(id)) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        int age = readInteger("Enter Age: ");

        if (age <= 0) {
            System.out.println("Invalid Age.");
            return;
        }

        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();

        if (department.isEmpty()) {
            System.out.println("Department cannot be empty.");
            return;
        }

        double marks = readDouble("Enter Marks: ");

        if (marks < 0 || marks > 100) {
            System.out.println("Marks should be between 0 and 100.");
            return;
        }

        Student student = new Student(
                id,
                name,
                age,
                department,
                marks
        );

        students.add(student);
        studentMap.put(id, student);
        linkedStudentMap.put(id, student);

        System.out.println("Student added successfully.");
    }

    // ---------------------------------------------------------
    // 2. DISPLAY ALL STUDENTS
    // ---------------------------------------------------------

    private static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-8s %-12s %-6s %-15s %-8s%n",
                "ID", "Name", "Age", "Department", "Marks");
        System.out.println("---------------------------------------------------------");

        for (Student student : students) {

            System.out.printf(
                    "%-8d %-12s %-6d %-15s %-8.1f%n",
                    student.getStudentID(),
                    student.getStudentName(),
                    student.getAge(),
                    student.getDepartment(),
                    student.getMarks()
            );
        }

        System.out.println("---------------------------------------------------------");
    }

    // ---------------------------------------------------------
    // 3. SEARCH STUDENT
    // ---------------------------------------------------------

    private static void searchStudent() {

        int id = readInteger("Enter Student ID: ");

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println();
        System.out.println("Student Found");
        System.out.println();
        displayStudentDetails(student);
    }

    // ---------------------------------------------------------
    // 4. UPDATE STUDENT
    // ---------------------------------------------------------

    private static void updateStudent() {

        int id = readInteger("Enter Student ID: ");

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        int age = readInteger("Enter New Age: ");

        if (age <= 0) {
            System.out.println("Invalid Age.");
            return;
        }

        System.out.print("Enter New Department: ");
        String department = scanner.nextLine().trim();

        if (department.isEmpty()) {
            System.out.println("Department cannot be empty.");
            return;
        }

        double marks = readDouble("Enter New Marks: ");

        if (marks < 0 || marks > 100) {
            System.out.println("Marks should be between 0 and 100.");
            return;
        }

        student.setStudentName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setMarks(marks);

        System.out.println("Student updated successfully.");
    }

    // ---------------------------------------------------------
    // 5. REMOVE STUDENT
    // ---------------------------------------------------------

    private static void removeStudent() {

        int id = readInteger("Enter Student ID: ");

        Student student = studentMap.get(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        studentMap.remove(id);
        linkedStudentMap.remove(id);

        System.out.println("Student removed successfully.");
    }

    // ---------------------------------------------------------
    // 6. DISPLAY STUDENTS BY DEPARTMENT
    // ---------------------------------------------------------

    private static void displayStudentsByDepartment() {

        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();

        boolean found = false;

        System.out.println();
        System.out.println("--------- "
                + department.toUpperCase()
                + " STUDENTS ---------");
        System.out.println();

        for (Student student : students) {

            if (student.getDepartment().equalsIgnoreCase(department)) {

                System.out.printf(
                        "%-5d %-10s %-10s %.1f%n",
                        student.getStudentID(),
                        student.getStudentName(),
                        student.getDepartment(),
                        student.getMarks()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found in this department.");
        }
    }

    // ---------------------------------------------------------
    // 7. DISPLAY TOP STUDENT
    // ---------------------------------------------------------

    private static void displayTopStudent() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student topStudent = students.get(0);

        for (Student student : students) {

            if (student.getMarks() > topStudent.getMarks()) {
                topStudent = student;
            }
        }

        System.out.println();
        System.out.println("====================================");
        System.out.println("          TOP STUDENT");
        System.out.println("====================================");
        System.out.println();
        System.out.println("Student ID : " + topStudent.getStudentID());
        System.out.println("Name       : " + topStudent.getStudentName());
        System.out.println("Department : " + topStudent.getDepartment());
        System.out.printf("Marks      : %.1f%n", topStudent.getMarks());
        System.out.println();
        System.out.println("====================================");
    }

    // ---------------------------------------------------------
    // 8. DISPLAY STUDENT MAP
    // ---------------------------------------------------------

    private static void displayStudentMap() {

        System.out.println();
        System.out.println("====================================");
        System.out.println("          STUDENT MAP");
        System.out.println("====================================");
        System.out.println();

        if (studentMap.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Map.Entry<Integer, Student> entry : studentMap.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " -> "
                            + entry.getValue().getStudentName()
            );
        }
    }

    // ---------------------------------------------------------
    // 9. SEARCH STUDENT USING HASHMAP
    // ---------------------------------------------------------

    private static void searchStudentUsingMap() {

        int id = readInteger("Enter Student ID: ");

        Student student = studentMap.get(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println();
        System.out.println("Student Found");
        System.out.println();
        System.out.println("ID         : " + student.getStudentID());
        System.out.println("Name       : " + student.getStudentName());
        System.out.println("Department : " + student.getDepartment());
        System.out.printf("Marks      : %.1f%n", student.getMarks());
    }

    // ---------------------------------------------------------
    // 10. DISPLAY LINKEDHASHMAP
    // ---------------------------------------------------------

    private static void displayStudentsUsingLinkedHashMap() {

        System.out.println();
        System.out.println("Insertion Order Maintained");
        System.out.println();

        if (linkedStudentMap.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Map.Entry<Integer, Student> entry
                : linkedStudentMap.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " -> "
                            + entry.getValue().getStudentName()
            );
        }
    }

    // ---------------------------------------------------------
    // FIND STUDENT
    // ---------------------------------------------------------

    private static Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getStudentID() == id) {
                return student;
            }
        }

        return null;
    }

    // ---------------------------------------------------------
    // DISPLAY STUDENT DETAILS
    // ---------------------------------------------------------

    private static void displayStudentDetails(Student student) {

        System.out.println("ID         : " + student.getStudentID());
        System.out.println("Name       : " + student.getStudentName());
        System.out.println("Age        : " + student.getAge());
        System.out.println("Department : " + student.getDepartment());
        System.out.printf("Marks      : %.1f%n", student.getMarks());
    }

    // ---------------------------------------------------------
    // INTEGER INPUT
    // ---------------------------------------------------------

    private static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // ---------------------------------------------------------
    // DOUBLE INPUT
    // ---------------------------------------------------------

    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Double.parseDouble(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    }

