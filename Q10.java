import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    private final String usn;
    private final String name;
    private final Integer marks;
    private final Result resultStatus;

    Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        this.resultStatus = evaluate(marks);
    }

    private static Result evaluate(Integer marks) {
        int m = marks;
        if (m == -1) {
            return Result.ABSENT;
        } else if (m >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    String getUsn() {
        return usn;
    }

    String getName() {
        return name;
    }

    Integer getMarks() {
        return marks;
    }

    Result getResultStatus() {
        return resultStatus;
    }

    void display() {
        String marksText = resultStatus == Result.ABSENT ? "N/A" : String.valueOf(marks);
        System.out.printf("%-12s %-20s %-8s %-8s%n", usn, name, marksText, resultStatus);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        List<Integer> markList = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nStudent " + i);
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            int input;
            while (true) {
                System.out.print("Enter Marks (0-100, -1 for absent): ");
                input = sc.nextInt();
                sc.nextLine();
                if (input == -1 || (input >= 0 && input <= 100)) {
                    break;
                }
                System.out.println("Invalid marks. Try again.");
            }

            Integer boxedMarks = input;
            Student s = new Student(usn, name, boxedMarks);
            students.add(s);

            if (s.getResultStatus() != Result.ABSENT) {
                markList.add(s.getMarks());
            }
        }

        System.out.println("\n================ RESULT SHEET ================");
        System.out.printf("%-12s %-20s %-8s %-8s%n", "USN", "Name", "Marks", "Status");
        System.out.println("----------------------------------------------");
        for (Student s : students) {
            s.display();
        }

        int total = 0;
        int highest = Integer.MIN_VALUE;
        for (Integer m : markList) {
            total += m;
            if (m > highest) {
                highest = m;
            }
        }

        int pass = 0, fail = 0, absent = 0;
        for (Student s : students) {
            switch (s.getResultStatus()) {
                case PASS:
                    pass++;
                    break;
                case FAIL:
                    fail++;
                    break;
                case ABSENT:
                    absent++;
                    break;
            }
        }

        System.out.println("\n================ SUMMARY ================");
        System.out.println("Total Students : " + students.size());
        System.out.println("Passed         : " + pass);
        System.out.println("Failed         : " + fail);
        System.out.println("Absent         : " + absent);

        if (!markList.isEmpty()) {
            double average = (double) total / markList.size();
            System.out.println("Highest Marks  : " + highest);
            System.out.printf("Average Marks  : %.2f%n", average);
        } else {
            System.out.println("No marks available for calculation.");
        }

        sc.close();

        System.out.println();
        System.out.println("Koushik kalyan N");
        System.out.println("1WN25CS112");
    }
}
