public class Main {
    public static void main(String[] args) {

        System.out.println("COMMUNITY HEALTH-CENTRE SYSTEM - PROBLEM ANALYSIS");

        System.out.println("\nInputs:");
        System.out.println("Patient ID, name, age, category, doctor, date/time, emergency flag, payment");

        System.out.println("\nOutputs:");
        System.out.println("Registration confirmation, token, appointment status, queue order, bill, daily summary");

        System.out.println("\nCandidate Classes and Responsibilities:");
        System.out.println("1. Patient - Stores patient details and category");
        System.out.println("2. Doctor - Stores doctor details and consultation fee");
        System.out.println("3. Appointment - Connects patient, doctor and time slot");
        System.out.println("4. Token - Identifies patient's queue position");
        System.out.println("5. Bill - Calculates amount payable");
        System.out.println("6. QueueManager - Selects next patient by priority");
        System.out.println("7. HealthCentre - Coordinates registration and appointments");

        System.out.println("\nBusiness Rules:");
        System.out.println("1. Patient IDs and daily token numbers must be unique.");
        System.out.println("2. A doctor cannot have two appointments in the same time slot.");
        System.out.println("3. Emergency patients receive highest priority.");
        System.out.println("4. Senior citizens receive next priority.");
        System.out.println("5. Remaining patients are served in arrival order.");
        System.out.println("6. Age and fees must not be negative.");
        System.out.println("7. If no slot is free, offer another slot or waiting list.");
    }
}
