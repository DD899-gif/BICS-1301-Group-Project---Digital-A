
package com.mycompany.mahallah_cafe_sales;

import java.util.Scanner;

public class Mahallah_Cafe_Sales {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int choose = 0;
        
        do{
        System.out.println("Test");
        System.out.println("==== MAHALLAH CAFE SALES ====");
        System.out.println();
        System.out.println("1. Display Menu");
        System.out.println("2. Record Sales");
        System.out.println("3. Add New Item");
        System.out.println("4. Update Item");
        System.out.println("5. Delete Item");
        System.out.println("6. Show Transactions");
        System.out.println("7. Summary Report");
        System.out.println("8. Exit");
        System.out.println();
        
        System.out.print("Choose: ");
        choose = input.nextInt();
        
        switch (choose){
            case 1:break;
            case 8: break;
            default : System.out.println("Invalid input"); break;
        }
        }while(choose != 8);
    }
}
// test by umarsafwan
