import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int size;
        do {
            size = scanner.nextInt();
            if (size <= 0) {
                System.out.print("Please enter a positive number: ");
            }
        } while (size <= 0);

        Student[] students = new Student[size];

        for (int i = 0; i < size; i++) {
            int id;
            boolean duplicate;
            do {
                System.out.print("Enter unique ID for student " + (i + 1) + ": ");
                id = scanner.nextInt();
                duplicate = false;
                for (int j = 0; j < i; j++) {
                    if (students[j] != null && students[j].getId() == id) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) {
                    System.out.println("ID already used. Enter another ID.");
                }
            } while (duplicate);

            System.out.print("Enter name: ");
            String name = scanner.next();

            double mathGrade;
            do {
                System.out.print("Enter math grade (0-100): ");
                mathGrade = scanner.nextDouble();
                if (mathGrade < 0 || mathGrade > 100) {
                    System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                }
            } while (mathGrade < 0 || mathGrade > 100);

            double scienceGrade;
            do {
                System.out.print("Enter science grade (0-100): ");
                scienceGrade = scanner.nextDouble();
                if (scienceGrade < 0 || scienceGrade > 100) {
                    System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                }
            } while (scienceGrade < 0 || scienceGrade > 100);

            students[i] = new Student(id, name, mathGrade, scienceGrade);
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Display all");
            System.out.println("2. Search by ID");
            System.out.println("3. Update grades");
            System.out.println("4. Highest average");
            System.out.println("5. Display passed");
            System.out.println("6. Pass/fail totals");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Total students: " + Student.getStudentCount());
                    for (Student s : students) {
                        if (s != null) s.displayInfo();
                    }
                    break;
                case 2:
                    System.out.print("Enter ID to search: ");
                    int searchId = scanner.nextInt();
                    boolean found = false;
                    for (Student s : students) {
                        if (s != null && s.getId() == searchId) {
                            s.displayInfo();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int updateId = scanner.nextInt();
                    boolean updated = false;
                    for (Student s : students) {
                        if (s != null && s.getId() == updateId) {
                            double newMath;
                            do {
                                System.out.print("Enter new math grade (0-100): ");
                                newMath = scanner.nextDouble();
                                if (newMath < 0 || newMath > 100) {
                                    System.out.println("Invalid grade.");
                                }
                            } while (newMath < 0 || newMath > 100);
                            s.setMathGrade(newMath);

                            double newScience;
                            do {
                                System.out.print("Enter new science grade (0-100): ");
                                newScience = scanner.nextDouble();
                                if (newScience < 0 || newScience > 100) {
                                    System.out.println("Invalid grade.");
                                }
                            } while (newScience < 0 || newScience > 100);
                            s.setScienceGrade(newScience);

                            System.out.println("Grades updated.");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Student not found.");
                    }
                    break;
                case 4:
                    Student highest = null;
                    for (Student s : students) {
                        if (s != null) {
                            if (highest == null || s.getAverage() > highest.getAverage()) {
                                highest = s;
                            }
                        }
                    }
                    if (highest != null) highest.displayInfo();
                    break;
                case 5:
                    boolean anyPassed = false;
                    for (Student s : students) {
                        if (s != null && s.getStatus().equals("Pass")) {
                            s.displayInfo();
                            anyPassed = true;
                        }
                    }
                    if (!anyPassed) {
                        System.out.println("No students passed");
                    }
                    break;
                case 6:
                    int passed = 0, failed = 0;
                    for (Student s : students) {
                        if (s != null) {
                            if (s.getStatus().equals("Pass")) passed++;
                            else failed++;
                        }
                    }
                    System.out.println("Passed: " + passed);
                    System.out.println("Failed: " + failed);
                    break;
                case 0:
                    System.out.println("Exiting program.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}