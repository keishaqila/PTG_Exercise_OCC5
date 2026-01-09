public class Department {
    private String departmentName;
    private Doctor[] doctors;
    private int count = 0;

    private String[] illnesses = {"Heart Pain", "Flu", "Skin Rash","Stomach Pain","Children's Health"};
    private String[] specializations = {"Cardiologist", "General Physician", "Dermatologist","Gastroenterologist","Pediatrician"};

    public Department(String departmentName, int maxDoctors) {
        this.departmentName = departmentName;
        doctors = new Doctor[maxDoctors];
    }

    public void addDoctor(Doctor doctor) {
        doctors[count++] = doctor;
    }

    public Doctor findAvailableDoctor(Patient patient) {
        String neededSpec = getSpecializationForIllness(patient.getIllness());

        if (neededSpec == null) {
            System.out.println("Illness not recognized.");
            return null;
        }

        for (int i = 0; i < count; i++) {
            if (doctors[i].checkAvailability() &&
                    doctors[i].getSpecialization()
                            .equalsIgnoreCase(neededSpec)) {

                return doctors[i];
            }
        }
        return null;
    }

    public String getSpecializationForIllness(String illness) {
        for (int i = 0; i < illnesses.length; i++) {
            if (illnesses[i].equalsIgnoreCase(illness)) {
                return specializations[i];
            }
        }
        return null;
    }

}
