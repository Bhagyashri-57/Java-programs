
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

class Medicine {

    String name;
    String dosage;
    String time;
    boolean taken;

    Medicine(String name, String dosage, String time) {
        this.name = name;
        this.dosage = dosage;
        this.time = time;
        this.taken = false;
    }
}

public class SmartMedicineDispenser {

    static ArrayList<Medicine> medicines = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm");

    static void addMedicine() {

        System.out.print("Enter medicine name: ");
        String name = sc.nextLine();

        System.out.print("Enter prescribed dosage: ");
        String dosage = sc.nextLine();

        System.out.print("Enter time (HH:mm): ");
        String time = sc.nextLine();

        try {
            LocalTime.parse(time, formatter);

            medicines.add(new Medicine(name, dosage, time));

            System.out.println("Medicine added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid time! Use HH:mm format.");
        }
    }

    static void viewMedicines() {

        if (medicines.isEmpty()) {
            System.out.println("No medicines registered.");
            return;
        }

        System.out.println("\n----- MEDICINE SCHEDULE -----");

        for (int i = 0; i < medicines.size(); i++) {

            Medicine m = medicines.get(i);

            System.out.println("\nMedicine ID: " + (i + 1));
            System.out.println("Name: " + m.name);
            System.out.println("Dosage: " + m.dosage);
            System.out.println("Time: " + m.time);
            System.out.println("Status: "
                    + (m.taken ? "Taken" : "Pending"));
        }
    }

    static void checkReminder() {

        LocalTime currentTime = LocalTime.now();

        boolean found = false;

        System.out.println("\n----- MEDICINE REMINDERS -----");

        for (Medicine m : medicines) {

            LocalTime medicineTime =
                    LocalTime.parse(m.time, formatter);

            if (!m.taken &&
                !medicineTime.isAfter(currentTime)) {

                System.out.println(
                    "Reminder: " + m.name
                    + " | Dosage: " + m.dosage
                    + " | Scheduled: " + m.time
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending reminders are due.");
        }
    }

    // Mark medicine as taken
    static void markAsTaken() {

        viewMedicines();

        if (medicines.isEmpty()) {
            return;
        }

        System.out.print("\nEnter medicine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 1 && id <= medicines.size()) {

            Medicine m = medicines.get(id - 1);

            if (m.taken) {
                System.out.println("Already marked as taken.");
            } else {
                m.taken = true;
                System.out.println(
                    m.name + " marked as taken successfully!"
                );
            }

        } else {
            System.out.println("Invalid medicine ID!");
        }
    }

    public static void main(String[] args) {

        int choice;

        System.out.println("=================================");
        System.out.println("     SMART MEDICINE DISPENSER");
        System.out.println("=================================");

        do {

            System.out.println("\n1. Add Medicine");
            System.out.println("2. View Medicine Schedule");
            System.out.println("3. Check Medicine Reminder");
            System.out.println("4. Mark Medicine as Taken");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addMedicine();
                    break;

                case 2:
                    viewMedicines();
                    break;

                case 3:
                    checkReminder();
                    break;

                case 4:
                    markAsTaken();
                    break;

                case 5:
                    System.out.println(
                        "Thank you for using Smart Medicine Dispenser!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
