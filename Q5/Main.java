class Patient {
    int patientId;
    String name;

    static int patientCount = 0;
    static String centreName = "Community Health Centre";

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
        patientCount++;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
    }

    static void displayCount() {
        System.out.println("Total registered patients: " + patientCount);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Centre: " + Patient.centreName);

        Patient p1 = new Patient(101, "Ravi");
        Patient p2 = new Patient(102, "Priya");
        Patient p3 = new Patient(103, "Arun");

        p1.display();
        p2.display();
        p3.display();

        Patient.displayCount();

        System.out.println("\nObject lifecycle:");
        System.out.println("Objects are created using the new keyword.");
        System.out.println("Objects become eligible for garbage collection when unreachable.");
    }
}
