package Oops_Project_02;

import java.util.Scanner;

public class Showroom implements utility {
    String showroomName;
    String showroomAdd;
    String carStock;
    String managerName;
    String contactNo;
    public void get_Details(){
        System.out.println("Showroom Name: "+ showroomName);
        System.out.println("Showroom Address: "+ showroomAdd);
        System.out.println("Car Available: "+ carStock);
        System.out.println("Manager Name: "+ managerName);
        System.out.println("Contact Number: "+ contactNo);

    }
    public void set_Details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("============================================Showroom Details========================================");
        System.out.print("Showroom Name: ");
        showroomName = sc.nextLine();
        System.out.print("Showroom Address: ");
        showroomAdd = sc.nextLine();
        System.out.print("Car Available: ");
        carStock = sc.nextLine();
        System.out.print("Showroom Manager Name: ");
        managerName = sc.nextLine();
        System.out.print("Showroom Contact Number: ");
        contactNo = sc.nextLine();

    }
}
