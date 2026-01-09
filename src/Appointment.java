public class Appointment {
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String date;

    public Appointment(int appointmentId, Doctor doctor, Patient patient, String date) {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    public void confirm() {
        System.out.println("Appointment confirmed on " + date);
    }

    public void cancel() {
        System.out.println("Appointment cancelled.");
    }
}
