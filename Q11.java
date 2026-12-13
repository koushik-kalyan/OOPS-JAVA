import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class PatientRecord<T1, T2> {
    private final List<T1> patientIds = new ArrayList<>();
    private final List<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        patientIds.add(patientID);
        doctors.add(doctorAssigned);
    }

    void displayRecord() {
        if (patientIds.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.printf("%-5s %-15s %-25s%n", "No.", "Patient ID", "Doctor Assigned");
        System.out.println("------------------------------------------------");
        for (int i = 0; i < patientIds.size(); i++) {
            System.out.printf("%-5d %-15s %-25s%n", (i + 1), patientIds.get(i), doctors.get(i));
        }
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphaNumericRecords = new PatientRecord<>();
        PatientRecord<String, String> numericRecords = new PatientRecord<>();

        System.out.print("Enter number of alphanumeric patient records: ");
        int n1 = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= n1; i++) {
            System.out.println("\nAlphanumeric Record " + i);
            System.out.print("Enter Patient ID (e.g., P101): ");
            String id = br.readLine().trim();
            System.out.print("Enter Doctor Name: ");
            String doctor = br.readLine().trim();
            alphaNumericRecords.addRecord(id, doctor);
        }

        System.out.print("\nEnter number of numeric patient records: ");
        int n2 = Integer.parseInt(br.readLine().trim());
        for (int i = 1; i <= n2; i++) {
            System.out.println("\nNumeric Record " + i);
            System.out.print("Enter Patient ID (digits only): ");
            String id = br.readLine().trim();
            System.out.print("Enter Doctor Name: ");
            String doctor = br.readLine().trim();
            numericRecords.addRecord(id, doctor);
        }

        System.out.println("\n===== ALPHANUMERIC PATIENT RECORDS =====");
        alphaNumericRecords.displayRecord();

        System.out.println("\n===== NUMERIC PATIENT RECORDS =====");
        numericRecords.displayRecord();

        br.close();

        System.out.println();
        System.out.println("Koushik kalyan N");
        System.out.println("1WN25CS112");
    }
}
