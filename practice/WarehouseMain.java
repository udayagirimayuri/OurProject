package practice;
//WarehouseMain.java
//Main class for Warehouse Bin Packing Assistant

import java.util.ArrayList;
import java.util.Scanner;

import aaa.Bin;

public class WarehouseMain {

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     System.out.println("=======================================");
     System.out.println("     WAREHOUSE BIN PACKING SYSTEM      ");
     System.out.println("=======================================\n");

     // Get bin capacity from user
     System.out.print("Enter Bin Maximum Weight: ");
     double binMaxWeight = sc.nextDouble();

     System.out.print("Enter Bin Maximum Volume: ");
     double binMaxVolume = sc.nextDouble();

     // Get number of items
     System.out.print("\nEnter number of items to pack: ");
     int n = sc.nextInt();

     ArrayList<WarehouseItem> items = new ArrayList<>();

     // Read item details
     for (int i = 1; i <= n; i++) {
         System.out.println("\nEnter details for Item " + i);

         System.out.print("Item ID: ");
         String id = sc.next();

         System.out.print("Weight: ");
         double w = sc.nextDouble();

         System.out.print("Volume: ");
         double v = sc.nextDouble();

         WarehouseItem item = new RegularItem(id, w, v);
         items.add(item);
     }

     // Packing logic (Next-Fit Algorithm)
     ArrayList<Bin> bins = new ArrayList<>();
     int binCount = 1;

     Bin currentBin = new Bin("Bin-" + binCount, binMaxWeight, binMaxVolume);
     bins.add(currentBin);

     for (WarehouseItem item : items) {
         if (!currentBin.addItem(item)) {
             binCount++;
             currentBin = new Bin("Bin-" + binCount, binMaxWeight, binMaxVolume);
             currentBin.addItem(item);
             bins.add(currentBin);
         }
     }

     // Display final packing result
     System.out.println("\n=======================================");
     System.out.println("           PACKING RESULT              ");
     System.out.println("=======================================\n");

     for (Bin bin : bins) {
         bin.displayBin();
     }

     System.out.println("\nTotal Bins Used: " + bins.size());
     System.out.println("\nThank you for using the system!");

     sc.close();
 }
}

