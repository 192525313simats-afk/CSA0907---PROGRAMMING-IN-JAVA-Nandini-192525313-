public class Main {
    public static void main(String[] args) {
        int patientId = 101;
        String patientName = "Ravi";
        int age = 65;
        boolean emergency = false;
        double consultationFee = 250.50;
        char category = 'S';

        String[] doctors = {"Dr. Kumar", "Dr. Priya", "Dr. Arun"};

        String[][] slots = {
            {"9:00 AM", "10:00 AM"},
            {"11:00 AM", "12:00 PM"},
            {"2:00 PM"}
        };

        System.out.println("PATIENT DETAILS");
        System.out.println("ID: " + patientId);
        System.out.println("Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Emergency: " + emergency);
        System.out.println("Category: " + category);
        System.out.println("Fee: " + consultationFee);

        System.out.println("\nDOCTORS");
        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i]);
        }

        System.out.println("\nAVAILABLE SLOTS");
        for (int i = 0; i < slots.length; i++) {
            for (int j = 0; j < slots[i].length; j++) {
                System.out.println(slots[i][j]);
            }
        }

        System.out.println("\nVALIDATION");
        if (age < 0) {
            System.out.println("Invalid age");
        } else if (consultationFee < 0) {
            System.out.println("Invalid fee");
        } else {
            System.out.println("Patient details are valid");
        }

        System.out.println("\nPrecision Risk:");
        System.out.println("Using double for money may cause rounding errors.");
        System.out.println("BigDecimal is preferred for accurate bill calculations.");
    }
}
