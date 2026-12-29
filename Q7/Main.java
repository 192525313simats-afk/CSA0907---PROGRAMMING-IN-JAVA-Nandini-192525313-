class Patient {
    int patientId;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.patientId = id;
        this.name = name;
        this.age = age;
    }

    int getPriority() {
        return 3;
    }

    double getFee() {
        return 300.0;
    }

    void display() {
        System.out.println("ID: " + patientId);
        System.out.println("Name: " + name);
    }

    // Method overloading
    void display(String message) {
        System.out.println(message + " " + name);
    }

    final void showCentre() {
        System.out.println("Community Health Centre");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Patient)) return false;

        Patient other = (Patient) obj;
        return patientId == other.patientId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(patientId);
    }
}

class EmergencyPatient extends Patient {
    EmergencyPatient(int id, String name, int age) {
        super(id, name, age);
    }

    @Override
    int getPriority() {
        return 1;
    }

    @Override
    double getFee() {
        return 500.0;
    }
}

class SeniorPatient extends Patient {
    SeniorPatient(int id, String name, int age) {
        super(id, name, age);
    }

    @Override
    int getPriority() {
        return 2;
    }
}

public class Main {
    public static void main(String[] args) {
        Patient[] patients = {
            new Patient(101, "Ravi", 30),
            new SeniorPatient(102, "Priya", 65),
            new EmergencyPatient(103, "Arun", 40)
        };

        for (Patient p : patients) {
            p.display();
            System.out.println("Priority: " + p.getPriority());
            System.out.println("Fee: " + p.getFee());
            System.out.println();
        }

        patients[0].display("Welcome");

        System.out.println("\nPatient ID comparison:");
        Patient p1 = new Patient(101, "Ravi", 30);
        Patient p2 = new Patient(101, "Ravi", 30);

        System.out.println("Equal: " + p1.equals(p2));
        System.out.println("Hash code: " + p1.hashCode());

        p1.showCentre();
    }
}
