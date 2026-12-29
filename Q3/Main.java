public class Main {
    public static void main(String[] args) {
        String patientName = "Ravi";
        int age = 65;
        boolean emergency = false;
        int token = 12;

        String[] availableSlots = {
            "9:00 AM", "10:00 AM", "11:00 AM"
        };

        String selectedSlot = "";

        System.out.println("APPOINTMENT SLOT ALLOCATION");

        for (int i = 0; i < availableSlots.length; i++) {
            System.out.println("Available slot: " + availableSlots[i]);

            if (i == 1) {
                selectedSlot = availableSlots[i];
                break;
            }
        }

        if (selectedSlot.equals("")) {
            System.out.println("No slot available. Added to waiting list.");
        } else {
            System.out.println("Selected slot: " + selectedSlot);
        }

        int priority;

        if (emergency) {
            priority = 1;
        } else if (age >= 60) {
            priority = 2;
        } else {
            priority = 3;
        }

        System.out.println("\nQUEUE DETAILS");
        System.out.println("Patient: " + patientName);
        System.out.println("Token: " + token);
        System.out.println("Priority: " + priority);

        switch (priority) {
            case 1:
                System.out.println("Emergency patient - First priority");
                break;
            case 2:
                System.out.println("Senior citizen - Second priority");
                break;
            default:
                System.out.println("Normal patient - Regular queue");
        }
    }
}
