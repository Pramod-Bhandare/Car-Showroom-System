package Oops_Project_02;

import java.util.Scanner;

public class Car extends Showroom implements utility{
    String carId;
    String carName;
    String carModel;
    String color;
    String enginType;
    double price;
    double mileage;
    int seatingCapacity;
    int stockQuantity;

    public void get_Details(){
        System.out.println("Car Id: "+ carId);
        System.out.println("Car Name: "+ carName);
        System.out.println("Car Model: "+ carModel);
        System.out.println("Car Color: "+ color);
        System.out.println("Car Engin: "+ enginType);
        System.out.println("Car Price: "+ price);
        System.out.println("Car mileage: "+ mileage);
        System.out.println("Car Seater: "+ seatingCapacity);
        System.out.println("Cars Stock: "+ stockQuantity);
    }

    public void set_Details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================Car Details=======================================");
        System.out.print("Car Id: ");
        carId = sc.nextLine();
        System.out.print("Car Name: ");
        carName = sc.nextLine();
        System.out.print("Car Model: ");
        carModel = sc.nextLine();
        System.out.print("Car Color: ");
        color = sc.nextLine();
        System.out.print("Car Engin: ");
        enginType = sc.nextLine();
        System.out.print("Car Price: ");
        price = sc.nextDouble();
        System.out.print("Car Mileage: ");
        mileage = sc.nextDouble();
        System.out.print("Car Seater: ");
        seatingCapacity = sc.nextInt();
        System.out.print("Car Stock: ");
        stockQuantity = sc.nextInt();

        sc.nextLine();
    }
}
