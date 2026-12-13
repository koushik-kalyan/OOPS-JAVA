import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

class Student {
    private final String usn;
    private final String name;
    private final String branch;
    private final double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    String getUsn() {
        return usn;
    }

    String getName() {
        return name;
    }

    String getBranch() {
        return branch;
    }

    double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return String.format("%-12s %-20s %-8s %.2f", usn, name, branch, cgpa);
    }
}

class PlacementSystem {
    private final ArrayList<Student> studentList = new ArrayList<>();
    private final HashMap<String, Student> studentMap = new HashMap<>();

    void register(Student s) {
        String key = s.getUsn().toUpperCase();
        if (studentMap.containsKey(key)) {
            System.out.println("Registration failed. USN " + key + " is already registered.");
            return;
        }
        studentList.add(s);
        studentMap.put(key, s);
        System.out.println("Student " + s.getName() + " registered successfully.");
    }

    void searchByUsn(String usn) {
        Student s = studentMap.get(usn.toUpperCase());
        if (s == null) {
            System.out.println("No student found with USN " + usn.toUpperCase() + ".");
            return;
        }
        System.out.println("Student found:");
        System.out.printf("%-12s %-20s %-8s %-5s%n", "USN", "Name", "Branch", "CGPA");
        System.out.println(s);
    }

    void remove(String usn) {
        String key = usn.toUpperCase();
        Student s = studentMap.remove(key);
        if (s == null) {
            System.out.println("No student found with USN " + key + ". Nothing removed.");
            return;
        }
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            if (it.next().getUsn().equalsIgnoreCase(key)) {
                it.remove();
                break;
            }
        }
        System.out.println("Record of " + s.getName() + " (" + key + ") removed successfully.");
    }

    void displayAll() {
        if (studentList.isEmpty()) {
            System.out.println("No students are registered.");
            return;
        }
        System.out.println("Registered Students:");
        System.out.printf("%-12s %-20s %-8s %-5s%n", "USN", "Name", "Branch", "CGPA");
        System.out.println("-----------------------------------------------------");
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("Total registered: " + studentMap.size());
    }
}

public class Main {
    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static double readCgpa(Scanner sc) {
        while (true) {
            System.out.print("Enter CGPA (0-10): ");
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= 0 && v <= 10) {
                    return v;
                }
                System.out.println("CGPA must be between 0 and 10.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid CGPA.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlacementSystem system = new PlacementSystem();
        int choice;

        do {
            System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION SYSTEM =====");
            System.out.println("1. Register student");
            System.out.println("2. Search student by USN");
            System.out.println("3. Remove student record");
            System.out.println("4. Display all registered students");
            System.out.println("5. Exit");
            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().trim();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine().trim();
                    double cgpa = readCgpa(sc);
                    system.register(new Student(usn, name, branch, cgpa));
                    break;
                case 2:
                    System.out.print("Enter USN to search: ");
                    system.searchByUsn(sc.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Enter USN to remove: ");
                    system.remove(sc.nextLine().trim());
                    break;
                case 4:
                    system.displayAll();
                    break;
                case 5:
                    System.out.println("Exiting the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();

        System.out.println();
        System.out.println("Koushik kalyan N");
        System.out.println("1WN25CS112");
    }
}
