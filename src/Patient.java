import java.util.Scanner;

public class Patient extends Person {
    private String illness;

    public Patient(String name, String id, int age, String illness) {
        super(name, id, age);
        this.illness = illness;
    }

    public String getIllness() {
        return illness;
    }

    public void requestAppointment(Department dept) {
        Scanner sc = new Scanner(System.in);
        boolean confirmed = false;

        while (!confirmed) {
            System.out.print("\nEnter preferred appointment date: ");
            String date = sc.nextLine();

            System.out.println("\nAssigning you to a doctor...");
            Doctor doctor = dept.findAvailableDoctor(this);

            if (doctor == null) {
                System.out.println("❌ No available doctor for this date.");
                System.out.println("Please choose another date.");
            } else {
                System.out.println("\n✅ Doctor available!");
                System.out.println(doctor.getDetails());
                System.out.println("Appointment Date: " + date);

                System.out.print("\nConfirm appointment? (yes/no): ");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("yes")) {
                    doctor.assignPatient(this);
                    Appointment app = new Appointment(1, doctor, this, date);
                    app.confirm();
                    confirmed = true;
                } else {
                    System.out.println("Appointment cancelled. Please choose another date.");
                }
            }
        }
    }

    @Override
    public String getDetails() {
        return super.getDetails() + "\nIllness: " + illness;
    }
}
