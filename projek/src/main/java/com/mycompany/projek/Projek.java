
package com.mycompany.projek;
import java.util.Scanner;

public class Projek {

    
    public static void displayOption(){
        System.out.println("==== MAHALLAH CAFE SALES====\n");
        System.out.println("1. Display Menu\n2. Record Sales\n3. Add New Item\n4. Update Item\n5. Delete Item\n6. Show Transactions\n7. Summary Report\n8. Exit\n\n");    
    }
    
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       String[] name = new String[100];
       double[] price = new double[100];
       int[] sold = new int[100];
       int[] stock = new int[100];
       double[] total = new double[100];
       name[0]="Nasi Lemak"; name[1]="Fried Rice"; name[3]="Spaghetti";
       price[0]=3; price[1]=5; price[2]=6.50;
       sold[0]=20; sold[1]= 15; sold[2]=5;
       stock[0]=10; stock[1]=15; stock[2]=25;
       total[0]=60; total[1]= 75; total[2]=32.50;
       int choice=0;
       
       while(choice!=8){
           displayOption();
           System.out.print("Enter your choice:");
           choice = input.nextInt();
       }
    }
}
