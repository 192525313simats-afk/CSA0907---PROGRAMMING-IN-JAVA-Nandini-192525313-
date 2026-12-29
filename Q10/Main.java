import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    boolean emergency;
    boolean teleConsultation;
    double fee;

    Patient(int id, String name, int age,
            boolean emergency, boolean teleConsultation, double fee) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.emergency = emergency;
        this.teleConsultation = teleConsultation;
        this.fee = fee;
    }

    int getPriority() {
        if (emergency) {
            return 1;
        } else if (age >= 60) {
            return 2;
        } else {
            return 3;
        }
    }

    double calculateBill() {
        double amount = fee;

        if (age >= 60) {
            amount = amount * 0.80;
        }

        return amount;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Emergency: " + emergency);
        System.out.println("Tele-consultation: " + teleConsultation);
        System.out.println("Priority: " + getPriority());
        System.out.println("Bill Amount: Rs." + calculateBill());
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<Patient>();

        patients.add(new Patient(
            101, "Ravi", 35, false, false, 300
        ));

        patients.add(new Patient(
            102, "Priya", 65, false, true, 500
        ));

        patients.add(new Patient(
            103, "Arun", 45, true, false, 400
        ));

        patients.add(new Patient(
            104, "Kiran", 25, false, false, 300
        ));

        // Sort patients by priority
        Collections.sort(patients, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return Integer.compare(
                    p1.getPriority(), p2.getPriority()
                );
            }
        });

        System.out.println("COMMUNITY HEALTH-CENTRE SYSTEM");
        System.out.println("--------------------------------");

        int token = 1;
        double totalCollection = 0;

        for (Patient p : patients) {
            System.out.println("\nToken Number: " + token);
            p.display();

            totalCollection += p.calculateBill();
            token++;
        }

        System.out.println("\nDAILY SUMMARY");
        System.out.println("--------------------------------");
        System.out.println("Total Patients: " + patients.size());
        System.out.println("Total Collection: Rs." + totalCollection);

        System.out.println("\nQueue order:");
        System.out.println("1. Emergency patients");
        System.out.println("2. Senior citizens");
        System.out.println("3. Normal patients");

        System.out.println("\nTele-consultation is available for patients.");
        System.out.println("Eligible senior citizens receive a 20% sample discount.");
    }
}
