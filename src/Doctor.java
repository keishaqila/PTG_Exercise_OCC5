public class Doctor extends Person {
    private String specialization, department;
    private boolean isAvailable;

    public Doctor(String name, String id, int age, String specialization, String department) {
        super(name,id,age);
        this.specialization = specialization;
        this.department = department;
        this.isAvailable = true;
    }

    public String getSpecialization() { return specialization;}

    public boolean checkAvailability() {
        return isAvailable;
    }

    public void assignPatient(Patient patient) {
        isAvailable = false;
        System.out.println("Doctor " + name + "assigned to patient: " + patient.getName());
    }

    @Override
    public String getDetails(){
        return super.getDetails() +
                "\nSpecialization: " + specialization +
                "\nDepartment: " + department +
                "\nAvailable: " + isAvailable;
    }
}
