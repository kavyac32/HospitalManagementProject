import java.util.Scanner;

class Patient {

    static int idCounter = 100;
    int id;
    String name;

    void getData(Scanner sc) {
        id = ++idCounter;   // Automatic ID generate

        System.out.print("Enter Patient Name: ");
        name = sc.next();
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
    }
}

class Appointment extends Patient {

    String doctor;
    String date;

    void getAppointment(Scanner sc) {
        System.out.print("Enter Doctor Name: ");
        doctor = sc.next();

        System.out.print("Enter Date: ");
        date = sc.next();
    }

    void showAppointment() {
        display();
        System.out.println("Doctor: " + doctor);
        System.out.println("Date: " + date);
    }
}

public class HospitalSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Appointment a = new Appointment();
        int choice;

        do {
            System.out.println("\n1.Register Patient");
            System.out.println("2.Book Appointment");
            System.out.println("3.Show Details");
            System.out.println("4.Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    a.getData(sc);
                    break;

                case 2:
                    a.getAppointment(sc);
                    break;

                case 3:
                    a.showAppointment();
                    break;

                case 4:
                    System.out.println("Exit");
                    break;
            }

        } while (choice != 4);
    }
}