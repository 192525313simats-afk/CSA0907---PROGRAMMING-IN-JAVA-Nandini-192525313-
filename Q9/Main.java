class Patient {
    private int patientId;
    private String name;
    private int age;

    Patient(int patientId, String name, int age) {
        setPatientId(patientId);
        setName(name);
        setAge(age);
    }

    public void setPatientId(int patientId) {
        if (patientId > 0) {
            this.patientId = patientId;
        } else {
            throw new IllegalArgumentException("Invalid patient ID");
        }
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Invalid patient name");
        }
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid patient age");
        }
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    private int doctorId;
    private String name;
    private double consultationFee;

    Doctor(int doctorId, String name, double consultationFee) {
        if (doctorId <= 0 || name == null ||
            name.trim().isEmpty() || consultationFee < 0) {
            throw new IllegalArgumentException("Invalid doctor details");
        }

        this.doctorId = doctorId;
        this.name = name;
        this.consultationFee = consultationFee;
    }

    void display() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + name);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            Patient p = new Patient(101, "Ravi", 35);
            Doctor d = new Doctor(201, "Dr. Priya", 500);

            System.out.println("PATIENT DETAILS");
            p.display();

            System.out.println("\nDOCTOR DETAILS");
            d.display();

            System.out.println("\nValidation successful.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
