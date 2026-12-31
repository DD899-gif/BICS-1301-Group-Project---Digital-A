package com.mycompany.mahallah_cafe_sales;

import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;

public class Mahallah_Cafe_Sales {
    
    static final int MAX_TRANSACTIONS = 1000;
    
    //Transaction history (kept even if the item is later deleted or repriced)
    static int[] transID = new int[MAX_TRANSACTIONS];
    static String[] transName = new String[MAX_TRANSACTIONS];
    static double[] transPrice = new double[MAX_TRANSACTIONS];
    static int[] transQty = new int[MAX_TRANSACTIONS];
    static double[] transAmount = new double[MAX_TRANSACTIONS];
    static int transCount = 0;
    
    public static boolean isFull(){
        return transCount == MAX_TRANSACTIONS;
    }
    
    public static void addTransaction(int id,String itemName,double itemPrice,int quantity,double amount){
        transID[transCount] = id;
        transName[transCount] = itemName;
        transPrice[transCount] = itemPrice;
        transQty[transCount] = quantity;
        transAmount[transCount] = amount;
        transCount++;
    }
    
    public static void ShowTransactions(){
        if(transCount == 0){
            System.out.println("\nNo transactions recorded yet.\n");
            return;
        }
        
        String line = "\n-----------------------------------------------------------------------------------";
        System.out.println(line);
        System.out.printf("| %-5s| %-8s| %-20s| %-12s| %-10s| %-15s|%n","No.","ID","NAME","PRICE (RM)","Quantity","Amount (RM)");
        System.out.println(line);
        for(int i = 0; i < transCount; i++){
            System.out.printf("| %-5d| %-8d| %-20s| %-12.2f| %-10d| %-15.2f|%n",i+1,transID[i],transName[i],transPrice[i],transQty[i],transAmount[i]);
        }
        System.out.println(line + "\n");
    }
    
    public static void SummaryReport(String[] name,int[] sold,double[] total,int size,int openingQty,double openingRevenue){
        int sessionQty = 0;
        double sessionRevenue = 0;
        
        for(int i = 0; i < transCount; i++){
            sessionQty += transQty[i];
            sessionRevenue += transAmount[i];
        }
        
        System.out.println("\n========================================");
        System.out.println("             SUMMARY REPORT");
        System.out.println("========================================");
        System.out.println("Items on menu          : " + size);
        System.out.println("Transactions recorded  : " + transCount);
        System.out.println("Quantity sold (session): " + sessionQty);
        System.out.printf("Revenue (session)      : RM %.2f%n", sessionRevenue);
        System.out.println("Overall quantity sold  : " + (openingQty + sessionQty));
        System.out.printf("Overall revenue        : RM %.2f%n", openingRevenue + sessionRevenue);
        System.out.println("----------------------------------------");
        
        //Find best sellers among items currently on the menu
        int topQty = 0;
        int topRevenue = 0;
        for(int i = 1; i < size; i++){
            if(sold[i] > sold[topQty])
                topQty = i;
            if(total[i] > total[topRevenue])
                topRevenue = i;
        }
        
        if(size > 0 && sold[topQty] > 0){
            System.out.println("Best-selling (quantity) : " + name[topQty] + " (" + sold[topQty] + " sold)");
            System.out.printf("Top earner (revenue)   : %s (RM %.2f)%n", name[topRevenue], total[topRevenue]);
        }
        
        //Find worst sellers among items currently on the menu
        int bottomQty = 0;
        int bottomRevenue = 0;
        for(int i = 1; i < size; i++){
            if(sold[i] < sold[bottomQty])
                bottomQty = i;
            if(total[i] < total[bottomRevenue])
                bottomRevenue = i;
        }
        
        if(size > 0){
            System.out.println("Worst-selling (quantity): " + name[bottomQty] + " (" + sold[bottomQty] + " sold)");
            System.out.printf("Bottom earner (revenue): %s (RM %.2f)%n", name[bottomRevenue], total[bottomRevenue]);
        }
        System.out.println("====================================\n");
    }
    
    public static void displayOption(){
        System.out.println("\n==================================");
        System.out.println("       MAHALLAH CAFE SALES");
        System.out.println("==================================");
        System.out.println("1. Display Menu\n2. Record Sales\n3. Add New Item\n4. Update Price\n5. Delete Item\n6. Show Transactions\n7. Summary Report\n8. Exit");
        System.out.println("==================================");
    }
    
    public static void displayMenu(int[] menuID,String[] name,double[] price,int[] sold,double[] total,int size){
        int i;
        
            System.out.println("\n==========================================================================================");
    System.out.println("                                     CAFE MENU");
    System.out.println("==========================================================================================");

    System.out.printf("| %-8s | %-20s | %12s | %12s | %15s |%n", "ID", "ITEM NAME", "PRICE (RM)", "QTY SOLD", "TOTAL (RM)");

    System.out.println("------------------------------------------------------------------------------------------");

    for (i = 0; i < size; i++) {
        System.out.printf("| %-8d | %-20s | %12.2f | %12d | %15.2f |%n", menuID[i], name[i], price[i], sold[i], total[i]);
    }

    System.out.println("==========================================================================================");
    }
    
    public static void RecordSales(int[] menuID, String[] name, double[] price, int[] sold, double[] total, int size, Scanner input){
        
        int targetId;
        int targetIndex = -1;
        int quantity;
        double salesAmount;
        int i;
        
        if(isFull()){ // Check whether the transaction list is full
            System.out.println("\nTransaction list is full.\n");
            return;
        }
        
        System.out.print("Enter Item ID: ");
        targetId = input.nextInt();
        
        //Search for the selected item using its ID
        for(i = 0; i < size; i++){
            if(menuID[i] == targetId){
                targetIndex = i;
                break;
            }
        }
        
        //Check whether the item exists in the menu
        if(targetIndex == -1){
            System.out.println("\nSorry! Item ID not found in Menu.\n");
            return;
        }
        
        //Display item information
        System.out.println("Item Name: " + name[targetIndex]);
        System.out.printf("Price: RM %.2f%n", price[targetIndex]);
        
        //Validate the sales quantity
        do{
            System.out.print("Enter Quantity: ");
            quantity = input.nextInt();
            
            if(quantity <= 0){
                System.out.println("\nInvalid input! Only the quantity that has been sold.\n");
            }
        }while(quantity <= 0);
        
        //Calculate the total sales amount
        salesAmount = price[targetIndex] * quantity;
        
        //Update the item's sales records
        sold[targetIndex] += quantity;
        total[targetIndex] += salesAmount;
        
        //Save the transaction details
        addTransaction(menuID[targetIndex], name[targetIndex], price[targetIndex], quantity, salesAmount);
        
        System.out.println("\n----------------------------------");
        System.out.println("Sales recorded successfully!");
        System.out.printf("Total Amount: RM %.2f%n", salesAmount);
        System.out.println("----------------------------------\n");
    }
    
    public static void AddItem(int[] menuID,String[] name,double[] price,int[] sold,double[] total,int size,Scanner input){
        int newID=0;
        String newName;
        double newPrice;
        boolean check=false;
        int j=size-1;
        int i;

        //check if ID has been taken or not
        while (check==false){
            
            try{
            System.out.print("Enter ID: ");
            newID = input.nextInt();
            if (size>0){
                for(i=0;i<size;i++){
                    if(menuID[i]==newID){
                        System.out.print("\nID has been taken! Try another ID.\n");
                        break;
                    }
                    
                    if(newID <= 0){
                        System.out.println("\nInvalid ID! ID cannot be a negative number or zero.\n");
                        break;
                        
                    }
                    
                    if (i==j)
                        check=true;
                }
            }
            else
                check=true;
            }catch (InputMismatchException e){
                    System.out.println("\nInvalid input! Please enter a number.\n");
                    input.nextLine(); //discard the bad input
                    }
        }
        menuID[size]= newID;
        System.out.print("Enter Item Name: ");
        input.nextLine();
        newName = input.nextLine();
        name[size]=newName;

        do{
           System.out.print("Enter Item Price: ");
           newPrice = input.nextDouble();
          //check if the price is valid
           if(newPrice <= 0){
               System.out.println("\nInvalid price! Price must be greater than RM 0.00.\n");
           }
        }while(newPrice <= 0);
        
        price[size]=newPrice;
        
        sold[size]=0;
        total[size]=0;
        
        System.out.println("\nAdding success.\n");
        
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
            //Search for the item to be updated
            for (i=0;i<size;i++){
                if (menuID[i]==targetId){
                    targetIndex=i;
                    check=true;
                    break;
                }
                if(i==j){
                    System.out.println("\nID not found! Try another one.\n");
                }
            }
        } 
        do{
            System.out.print("Enter new price: ");
            newPrice = input.nextDouble();
            //check if the price is valid
            if (newPrice<0)
                System.out.println("\nInvalid input! Please try again.\n");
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
        
        //Search for the item to be deleted
        for(i = 0; i < size; i++){
            if(menuID[i] == targetId){
                targetIndex = i;
                break;
            }
        }
        
        //Check if item exists
        if(targetIndex == -1){
            System.out.println("\nSorry! Item ID not found in Menu.\n");
            return size;
        }
        
        //Shift remaining menu items to the left
        for(i = targetIndex; i < size - 1; i++){
            menuID[i] = menuID[i + 1];
            name[i] = name[i + 1];
            price[i] = price[i + 1];
            sold[i] = sold[i + 1];
            total[i] = total[i + 1];
        }
        
        //Clear the last array element after deletion
        menuID[size - 1] = 0;
        name[size - 1] = null;
        price[size - 1] = 0;
        sold[size - 1] = 0;
        total[size - 1] = 0;
        
        size--;
        
        System.out.println("\nItem deleted successfully!\n");
        
        return size;
    }
    
    public static void SortMenu(int[] menuID, String[] name, double[] price, int[] sold, double[] total, boolean[] updated, int size){

        //Ascending Order in Menu ID
        for (int i = 0; i < size - 1; i++) { //2D Array
           for (int j = 0; j < size - 1 - i; j++) {
              if (menuID[j] > menuID[j + 1]) {

                int tempID = menuID[j];
                menuID[j] = menuID[j + 1];
                menuID[j + 1] = tempID;

                String tempName = name[j];
                name[j] = name[j + 1];
                name[j + 1] = tempName;

                double tempPrice = price[j];
                price[j] = price[j + 1];
                price[j + 1] = tempPrice;

                int tempSold = sold[j];
                sold[j] = sold[j + 1];
                sold[j + 1] = tempSold;

                double tempTotal = total[j];
                total[j] = total[j + 1];
                total[j + 1] = tempTotal;

                boolean tempUpdated = updated[j];
                updated[j] = updated[j + 1];
                updated[j + 1] = tempUpdated;
                }
            }
        }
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
        
        //Sales made before this session, so deleting an item does not reduce overall figures
        int openingQty = 0;
        double openingRevenue = 0;
        for(int i = 0; i < size; i++){
            openingQty += sold[i];
            openingRevenue += total[i];
        }
        
        menuID = Arrays.copyOf(menuID,100);
        name = Arrays.copyOf(name,100);
        price = Arrays.copyOf(price,100);
        sold = Arrays.copyOf(sold,100);
        total = Arrays.copyOf(total,100);
        boolean[] updated = new boolean[100];
        
        do{
            displayOption();
            System.out.println();
        
            try{
            System.out.print("Select: ");
            choose = input.nextInt();
        
            switch (choose){
                case 1: displayMenu(menuID, name, price, sold, total, size); break;
                case 2: RecordSales(menuID, name, price, sold, total, size, input); break;
                case 3: 
                    if(size < menuID.length){
                        AddItem(menuID, name, price, sold, total, size, input);
                        size++;
                        
                        SortMenu(menuID, name, price, sold, total, updated, size); //Ascending Order in Menu ID
                    }
                    else{
                        System.out.println("\nMenu is full.\n");
                    }
                    break;
                case 4: UpdatePrice(menuID, price, size, input); break;
                case 5: size = DeleteItem(menuID, name, price, sold, total, size, input); break;
                case 6: ShowTransactions(); break;
                case 7: SummaryReport(name, sold, total, size, openingQty, openingRevenue); break;
                case 8: break;
                default : System.out.println("\nInvalid input!\n"); break;
            }
            
            }catch (InputMismatchException e){
                System.out.println("\nInvalid input! Please enter a number.\n");
                input.nextLine(); //discard the bad input
            }
        }while(choose != 8);
    }
}
