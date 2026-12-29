interface Notifiable {
    void sendNotification(String message);

    default void showNotificationType() {
        System.out.println("Notification through health centre system");
    }

    static void systemInfo() {
        System.out.println("Health Centre Notification System");
    }
}

interface Payable {
    double calculatePayment();
}

interface QueueEligible {
    int getQueuePriority();
}

abstract class Patient {
    int patientId;
    String name;

    Patient(int id, String name) {
        this.patientId = id;
        this.name = name;
    }

    abstract void displayDetails();
}

class RegisteredPatient extends Patient
        implements Notifiable, Payable, QueueEligible {

    double fee;
    int priority;

    RegisteredPatient(int id, String name, double fee, int priority) {
        super(id, name);
        this.fee = fee;
        this.priority = priority;
    }

    @Override
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Notification: " + message);
    }

    @Override
    public double calculatePayment() {
        return fee;
    }

    @Override
    public int getQueuePriority() {
        return priority;
    }
}

public class Main {
    public static void main(String[] args) {
        RegisteredPatient p =
            new RegisteredPatient(101, "Ravi", 400, 2);

        p.displayDetails();
        p.sendNotification("Your appointment is confirmed.");
        p.showNotificationType();

        System.out.println("Payment: " + p.calculatePayment());
        System.out.println("Queue Priority: " + p.getQueuePriority());

        Notifiable.systemInfo();
    }
}
