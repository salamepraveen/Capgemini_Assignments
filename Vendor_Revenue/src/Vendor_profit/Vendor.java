package Vendor_profit;

import java.util.Scanner;

public class Vendor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter total vendor resource hours: ");
        double VH = sc.nextDouble();

        System.out.print("Enter vendor billing rate per hour: ");
        double BR = sc.nextDouble();

        System.out.print("Enter vendor internal cost per hour: ");
        double ICR = sc.nextDouble();

        System.out.print("Enter hardware cost: ");
        double HC = sc.nextDouble();

        System.out.print("Enter software cost: ");
        double SC = sc.nextDouble();

        System.out.print("Enter software type (Common / Proprietary): ");
        String ST = sc.next();

        System.out.print("Enter external consultant hours: ");
        double CH = sc.nextDouble();

        System.out.print("Enter external consultant rate per hour: ");
        double CR = sc.nextDouble();

        System.out.print("Is hardware by client? (true/false): ");
        boolean hardwareByClient = sc.nextBoolean();

        System.out.print("Is software by client? (true/false): ");
        boolean softwareByClient = sc.nextBoolean();


      
        double vendorService = VH * BR;

        double clientHardware = 0;
        double clientSoftware = 0;
        double clientConsultant = CH * CR;

        if (hardwareByClient) {
            clientHardware = 0.30 * HC;
        }

        if (softwareByClient) {
            if (ST.equalsIgnoreCase("COMMON")) {
                clientSoftware = 0.50 * SC;
            } else if (ST.equalsIgnoreCase("PROPRIETARY")) {
                clientSoftware = 1.00 * SC;
            }
        }

        double totalRevenue = vendorService+ clientHardware+ clientSoftware+ clientConsultant;


      
        double vendorResource = VH * ICR;
        double consultantCost = CH * CR;

        double totalExpenses = vendorResource+ HC+ SC+ consultantCost;

        double PL = totalRevenue - totalExpenses;


     
        System.out.println("\n");
        if (PL > 0) {
            System.out.println("Vendor Profit: $" + PL);
        } else if (PL < 0) {
            System.out.println("Vendor Loss: $" + (PL));
        } else {
            System.out.println("No Profit, No Loss");
        }

        sc.close();
    }
}

