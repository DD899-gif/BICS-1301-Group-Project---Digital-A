
package com.mycompany.mahallah_cafe_sales;

import java.util.Scanner;
import java.util.Arrays;

public class Mahallah_Cafe_Sales {
    
    public static void displayOption(){
        System.out.println("==== MAHALLAH CAFE SALES ====\n");
        System.out.println("1. Display Menu\n2. Record Sales\n3. Add New Item\n4. Update Price\n5. Delete Item\n6. Show Transactions\n7. Summary Report\n8. Exit");
    }
    
    public static void displayMenu(int[] menuID,String[] name,double[] price,int[] sold,double[] total,int size){
        int i;
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("| %-10s| %-20s| %-20s| %-15s| %-15s|%n","ID","NAME","PRICE (RM)","Quantity Sold","Total (RM)");
        System.out.println("-------------------------------------------------------------------------------------------");
        for (i=0;i<size;i++)
        {
            System.out.printf("| %-10d| %-20s| %-20.2f| %-15d| %-15.2f|%n",menuID[i],name[i],price[i],sold[i],total[i]);
        }
        System.out.println("-------------------------------------------------------------------------------------------\n\n");
    }
    
    public static void RecordSales(int[] menuID, String[] name, double[] price, int[] sold, double[] total, int size, Scanner input){
        
        int targetId;
        int targetIndex = -1;
        int quantity;
        double salesAmount;
        int i;
        
        System.out.print("Enter Item ID: ");
        targetId = input.nextInt();
        
        //Search for the item in menu
        for(i = 0; i < size; i++){
            if(menuID[i] == targetId){
                targetIndex = i;
                break;
            }
        }
        
        //Check if item exists in menu
        if(targetIndex == -1){
            System.out.println("Sorry! Item ID not found in Menu.\n");
            return;
        }
        
        //Display item information
        System.out.println("Item Name: " + name[targetIndex]);
        System.out.printf("Price: RM %.2f%n", price[targetIndex]);
        
        //Ask for quantity
        do{
            System.out.print("Enter Quantity: ");
            quantity = input.nextInt();
            
            if(quantity <= 0){
                System.out.println("Invalid input. Please try again.");
            }
        }while(quantity <= 0);
        
        //Calculate sales
        salesAmount = price[targetIndex] * quantity;
        
        //Update sales records
        sold[targetIndex] += quantity;
        total[targetIndex] += salesAmount;
        
        System.out.println("Sales recorded successfully!");
        System.out.printf("Total Amount: RM %.2f%n%n", salesAmount);
    }
    
    public static void AddItem(int[] menuID,String[] name,double[] price,int[] sold,double[] total,int size,Scanner input){
        int newID=0;
        String newName;
        double newPrice;
        boolean check=false;
        int j=size-1;
        int i;
        
        while (check==false){
            System.out.print("Enter ID: ");
            newID = input.nextInt();
            if (size>0){
                for(i=0;i<size;i++){
                    if(menuID[i]==newID){
                        System.out.print("ID has been taken. Try another ID\n");
                        break;
                    }
                    if (i==j)
                        check=true;
                }
            }
            else
                check=true;
        }
        menuID[size]= newID;
        System.out.print("Enter Item Name: ");
        input.nextLine();
        newName = input.nextLine();
        name[size]=newName;
        System.out.print("Enter Item Price: ");
        newPrice = input.nextDouble();
        price[size]=newPrice;
        
        sold[size]=0;
        total[size]=0;
        
        System.out.println("Adding success\n");
        
    }
    
    public static void UpdatePrice(int[] menuID,double[] price,int size,Scanner input){
        int i;
        int j=size-1;
        int targetId;
        int targetIndex=0;
        double newPrice;
        boolean check = false;
        while (check==false){
            System.out.print("Enter Item ID you want to update its price: ");
            targetId = input.nextInt();
            for (i=0;i<size;i++){
                if (menuID[i]==targetId){
                    targetIndex=i;
                    check=true;
                    break;
                }
                if(i==j){
                    System.out.println("Id not found. Try another one.");
                }
            }
        }
        do{
            System.out.print("Enter new price: ");
            newPrice = input.nextDouble();
            if (newPrice<0)
                System.out.println("Invalid input. Please try again");
            else
                price[targetIndex]=newPrice;
        }while(newPrice<0);
    }
    
    public static int DeleteItem(int[] menuID, String[] name, double[] price, int[] sold, double[] total, int size, Scanner input){
        
        int targetId;
        int targetIndex = -1;
        int i;
        
        System.out.print("Enter Item ID to delete from Menu: ");
        targetId = input.nextInt();
        
        //Find the item
        for(i = 0; i < size; i++){
            if(menuID[i] == targetId){
                targetIndex = i;
                break;
            }
        }
        
        //Check if item exists
        if(targetIndex == -1){
            System.out.println("Sorry! Item ID not found in Menu.\n");
            return size;
        }
        
        //Shift all elements to the left
        for(i = targetIndex; i < size - 1; i++){
            menuID[i] = menuID[i + 1];
            name[i] = name[i + 1];
            price[i] = price[i + 1];
            sold[i] = sold[i + 1];
            total[i] = total[i + 1];
        }
        
        //Clear last element in array
        menuID[size - 1] = 0;
        name[size - 1] = null;
        price[size - 1] = 0;
        sold[size - 1] = 0;
        total[size - 1] = 0;
        
        size--;
        
        System.out.println("Item deleted successfully!\n");
        
        return size;
    }
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int choose = 0;
        int[] menuID = {101,102,103,104,105,106,107,201,202,203};
        String[] name = {"Fried Rice","Chicken Rice","Nasi Lemak","Roti Canai","Fried Noodles","Spaghetti","Chicken Chop","Tea","Coffee","Orange Juice"};
        double[] price = {5,7,3,1.5,3,6,8,1.5,2,3};
        int[] sold = {10,5,7,15,3,8,12,18,13,8};
        double[] total = {50,35,21,22.5,9,48,96,27,26,24};
        
        int size = menuID.length;
        
        menuID = Arrays.copyOf(menuID,100);
        name = Arrays.copyOf(name,100);
        price = Arrays.copyOf(price,100);
        sold = Arrays.copyOf(sold,100);
        total = Arrays.copyOf(total,100);
        
        do{
            displayOption();
            System.out.println();
        
            System.out.print("Choose: ");
            choose = input.nextInt();
        
            switch (choose){
                case 1: displayMenu(menuID, name, price, sold, total, size); break;
                case 2: RecordSales(menuID, name, price, sold, total, size, input); break;
                case 3: AddItem(menuID, name, price, sold, total, size, input); size++; break;
                case 5: size = DeleteItem(menuID, name, price, sold, total, size, input); break;
                case 4: UpdatePrice(menuID, price, size, input); break;
                case 8: break;
                default : System.out.println("Invalid input"); break;
            }
        }while(choose != 8);
    }
}
