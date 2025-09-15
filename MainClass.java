package Oops_Project_02;
import java.util.*;

interface utility {
    public void get_Details();
    public void set_Details();
}

public class MainClass {

    static void main_menu() {
        System.out.println();
        System.out.println("======================= *** WELCOME TO SHOWROOM MANAGEMENT SYSTEM *** =======================");
        System.out.println();
        System.out.println("=============================== *** ENTER YOUR CHOICE *** ===============================");
        System.out.println();
        System.out.println("1].ADD SHOWROOMS \t\t 2].ADD EMPLOYEES \t\t 3].ADD CARS");
        System.out.println();
        System.out.println("=============================== *** ENTER 0 TO EXIT *** ===============================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Showroom[] showroom = new Showroom[9];
        Employee[] employee = new Employee[6];
        Car[] car = new Car[9];

        int showroom_counter = 0;
        int employee_counter = 0;
        int car_counter = 0;
        int choice = -1;

        while (choice != 0) {
            main_menu();
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showroom[showroom_counter] = new Showroom();
                    showroom[showroom_counter].set_Details();
                    showroom_counter++;
                    break;

                case 2:
                    employee[employee_counter] = new Employee();
                    employee[employee_counter].set_Details();
                    employee_counter++;
                    break;

                case 3:
                    car[car_counter] = new Car();
                    car[car_counter].set_Details();
                    car_counter++;
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("ENTER VALID CHOICE!");
            }
        }
        sc.close();
    }
}

