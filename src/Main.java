import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Department dept = new Department("Medical", 5);

        dept.addDoctor(new Doctor("Ali", "D01", 45, "Cardiologist", "Medical"));
        dept.addDoctor(new Doctor("Sara", "D02", 38, "General Physician", "Medical"));
        dept.addDoctor(new Doctor("Lina", "D03", 40, "Dermatologist", "Medical"));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your ID: ");
        String id = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your symptoms: ");
        String illness = sc.nextLine();

        Patient p1 = new Patient(name, id, age, illness);

        p1.requestAppointment(dept);
    }
}
