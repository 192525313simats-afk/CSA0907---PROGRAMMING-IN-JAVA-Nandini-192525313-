class Patient {
    int patientId;
    String name;
    int age;

    Patient() {
        this.patientId = 0;
        this.name = "Unknown";
        this.age = 0;
    }

    Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    String doctorName;
    double fee;

    Doctor(String doctorName, double fee) {
        this.doctorName = doctorName;
        this.fee = fee;
    }

    void displayDoctor() {
        System.out.println("Doctor: " + doctorName);
        System.out.println("Fee: " + fee);
    }
}

class Appointment extends Patient {
    String date;
    String time;

    Appointment(int id, String name, int age, String date, String time) {
        super(id, name, age);
        this.date = date;
        this.time = time;
    }

    void displayAppointment() {
        displayPatient();
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
    }
}

class Bill {
    double calculate(double fee) {
        return fee;
    }

    double calculate(double fee, double discount) {
        return fee - discount;
    }
}

public class Main {
    public static void main(String[] args) {
        Appointment a = new Appointment(
            101, "Ravi", 35, "29-12-2026", "10:00 AM"
        );

        Doctor d = new Doctor("Dr. Priya", 500);
        Bill b = new Bill();

        System.out.println("APPOINTMENT DETAILS");
        a.displayAppointment();

        System.out.println("\nDOCTOR DETAILS");
        d.displayDoctor();

        System.out.println("\nBILL");
        System.out.println("Normal bill: " + b.calculate(d.fee));
        System.out.println("Discounted bill: " + b.calculate(d.fee, 100));
    }
}
