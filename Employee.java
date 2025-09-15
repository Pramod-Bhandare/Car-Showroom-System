package Oops_Project_02;

import java.util.Scanner;
import java.util.UUID;

public class Employee extends Showroom implements utility{
    String empId;
    String empName;
    String empRoll;
    String empContactNo;
    String email;
    double empSal;

    public void get_Details(){
        System.out.println("Emp ID: "+empId);
        System.out.println("Emp Name: "+empName);
        System.out.println("Emp Roll: "+empRoll);
        System.out.println("Emp Contact Number: "+empContactNo);
        System.out.println("Emp Email: "+email);
        System.out.println("Emp Salary: "+empSal);
    }
    public void set_Details(){
        Scanner sc = new Scanner(System.in);
        UUID uuid = UUID.randomUUID();
        empId = String.valueOf(uuid);
        System.out.println("==========================================Employee Details=========================================");

        System.out.print("Employee Name: ");
        empName = sc.nextLine();
        System.out.print("Employee Roll: ");
        empRoll = sc.nextLine();
        System.out.print("Employee Contact Number: ");
        empContactNo = sc.nextLine();
        System.out.print("Employee Email ID: ");
        email = sc.nextLine();
        System.out.print("Employee Salary: ");
        empSal = sc.nextDouble();
    }
}
