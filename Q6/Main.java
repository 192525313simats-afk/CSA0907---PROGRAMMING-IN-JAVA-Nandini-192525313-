class Patient {
    int patientId;
    String name;
    int age;

    Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class WalkInPatient extends Patient {
    WalkInPatient(int id, String name, int age) {
        super(id, name, age);
    }

    void type() {
        System.out.println("Patient Type: Walk-in");
    }
}

class AppointmentPatient extends Patient {
    String appointmentTime;

    AppointmentPatient(int id, String name, int age, String time) {
        super(id, name, age);
        this.appointmentTime = time;
    }

    void type() {
        System.out.println("Patient Type: Appointment");
        System.out.println("Appointment Time: " + appointmentTime);
    }
}

class EmergencyPatient extends Patient {
    String emergencyReason;

    EmergencyPatient(int id, String name, int age, String reason) {
        super(id, name, age);
        this.emergencyReason = reason;
    }

    void type() {
        System.out.println("Patient Type: Emergency");
        System.out.println("Reason: " + emergencyReason);
    }
}

public class Main {
    public static void main(String[] args) {
        WalkInPatient p1 = new WalkInPatient(101, "Ravi", 30);
        AppointmentPatient p2 =
            new AppointmentPatient(102, "Priya", 25, "10:00 AM");
        EmergencyPatient p3 =
            new EmergencyPatient(103, "Arun", 45, "Accident");

        p1.display();
        p1.type();

        System.out.println();

        p2.display();
        p2.type();

        System.out.println();

        p3.display();
        p3.type();
    }
}
