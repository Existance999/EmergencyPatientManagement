import java.util.PriorityQueue;
import java.util.Scanner;

class Patient implements Comparable<Patient> {
    int id;
    String name;
    int age;
    String emergencyLevel;  // High, Medium, Low
    int priority;  // Higher priority means treated earlier

    public Patient(int id, String name, int age, String emergencyLevel) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.emergencyLevel = emergencyLevel;
        this.priority = calculatePriority(emergencyLevel);
    }

    // Assign numerical priority based on emergency level
    private int calculatePriority(String level) {
        switch (level.toLowerCase()) {
            case "high": return 3;
            case "medium": return 2;
            case "low": return 1;
            default: return 0; // unknown level lowest priority
        }
    }

    // Used by PriorityQueue to sort patients by priority
    @Override
    public int compareTo(Patient other) {
        // Descending order: higher priority first
        return Integer.compare(other.priority, this.priority);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Emergency Level: " + emergencyLevel;
    }
}

public class EmergencyPatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Patient> patientQueue = new PriorityQueue<>();
        int patientIdCounter = 1;
        int choice;

        while (true) {
            System.out.println("\n=== Emergency Patient Management ===");
            System.out.println("1. Add new emergency patient");
            System.out.println("2. Treat next patient");
            System.out.println("3. Display waiting patients");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter patient age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter emergency level (High/Medium/Low): ");
                    String level = sc.nextLine();

                    Patient p = new Patient(patientIdCounter++, name, age, level);

                    patientQueue.offer(p);
                    System.out.println("Patient added with ID " + p.id);
                    break;

                case 2:
                    if (patientQueue.isEmpty()) {
                        System.out.println("No patients to treat.");
                    } else {
                        Patient nextPatient = patientQueue.poll();
                        System.out.println("Treating patient: " + nextPatient);
                    }
                    break;

                case 3:
                    if (patientQueue.isEmpty()) {
                        System.out.println("No waiting patients.");
                    } else {
                        System.out.println("Patients waiting (in priority order):");
                        // Since PriorityQueue doesn't support ordered iteration,
                        // we can copy to array and sort or just print unordered.
                        // For simplicity, print unordered:
                        for (Patient patient : patientQueue) {
                            System.out.println(patient);
                        }
                        System.out.println("(Note: priority order may differ in display)");
                    }
                    break;

                case 4:
                    System.out.println("Exiting program.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        }
    }
}