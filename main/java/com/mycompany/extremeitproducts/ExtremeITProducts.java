/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.extremeitproducts;

/**
 *
 * @author karab
 */

import java.util.Scanner;
/**
 *Name: Rakabe Karabo Freshly
 * Student number: 26015233
 * COM1321 Assignment 1 - Extreme IT Products
 */
public class ExtremeITProducts {
     
public static void main(String [] args){
     Scanner scanner = new Scanner(System.in);
     Products products = new Products();
     
    String startKey = "";
    while(!startKey.equalsIgnoreCase("exit")){
     System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
     System.out.println("***********************************");
     System.out.print("Enter (1) to lunch menu or any other key to exit: ");
     System.out.print(" > ");    
     startKey = scanner.nextLine(); 
     
     if (startKey.equals("1")){
         products.DisplayMenu(scanner);
      }else if (!startKey.equalsIgnoreCase("exit")){
          break;
      }else{
          break;
      }
    }
    scanner.close();
   }
}

        
    
     
    
    
        
        

