/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.extremeitproducts;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author karab
 */
class Products {
   
    private ArrayList<String>productCodes = new ArrayList<>();
    private ArrayList<String>productNames= new ArrayList<>();
    private ArrayList<String>productCategories = new ArrayList<>();
    private ArrayList<String>productWarranties = new ArrayList<>();
    private ArrayList<Double>productPrices = new ArrayList<>();
    private ArrayList<Integer>productStockLevels = new ArrayList<>();
    private ArrayList<String>productSuppliers = new ArrayList<>();
   
  
   
     private void removeAt(int index){
     productCodes.remove(index);
     productNames.remove(index);
     productCategories.remove(index);
     productWarranties.remove(index);
     productPrices.remove(index);
     productStockLevels.remove(index);
     productSuppliers.remove(index);
    
    }

  public  void DisplayMenu(Scanner scanner) {
      boolean running = true;
      while(running){
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new product.");
            System.out.println("(2) Search for a product.");
            System.out.println("(3) Update a product");
            System.out.println("(4) Delete a product");
            System.out.println("(5) Print report.");
            System.out.println("(6) Exit Application.");
            System.out.print(">");
            String menuChoice = scanner.nextLine();
       
     switch (menuChoice){
                case "1" :
                    CaptureProduct( scanner);
                    break;
                case "2" :
                 SearchProduct( scanner);
                    break;
                case "3" :
                     UpdateProduct(scanner);
                    break;
                case "4" :
                      DeleteProduct(scanner);
                break;
                case "5" :
                   PrintReport();
                   break;
                case "6" :
                   ExitApplication();
                    running = false;
                    break;
                default :
                    System.out.println("Invalid option, please try again");
     }
      }
  }
  public void SaveProduct(String code, String name, String category, String warranty, double price, int stockLevel, String supplier ){
      productCodes.add(code);
     productNames.add(name);
     productCategories.add(category);
     productWarranties.add(warranty);
     productPrices.add(price);
     productStockLevels.add(stockLevel);
     productSuppliers.add(supplier);
     
  }
  public void CaptureProduct(Scanner scanner){
    System.out.println("\nCAPTURE A NEW PRODUCT");
    System.out.println("*******************************");
    System.out.println("Enter the product code: ");
    String code = scanner.nextLine();
    System.out.println("Select the product category: ");
    System.out.println("Desktop - 1");
    System.out.println("Laptop - 2");
    System.out.println("Tablet - 3");
    System.out.println("Printer - 4");
    System.out.println("Gaming Console - 5 ");
    
   int catChoice = 0;
   String category ="";
   boolean valid = false;
   do{
     System.out.print("Enter product category choice (1-5) >> ");
     String input = scanner.nextLine();
     try{
         catChoice = Integer.parseInt(input);
         if(catChoice >=1&& catChoice <=5){
             valid = true;
             switch (catChoice){
                 case 1:
                     category = "Desktop";
                   break;
                 case 2:
                     category = "Laptop";
                  break;
                  case 3:
                     category = "Tablet";
                   break;
                 case 4:
                     category = "Printer";
                  break;
                  case 5:
                     category = "Gaming Console";
                   break;
                 
             }
     }else{
             
             System.out.println("Invalid category. Please enter 1 to 5");
         }
     
    }catch (NumberFormatException e){
        System.out.println("Invalid category. Please enter 1 to 5");
      
    }
   }while( !valid);
   System.out.print("Enter product warranty. Enter (1) fot 6 months or any other key for 2 years: ");
   String warrantyKey = scanner.nextLine();
   String warranty= warrantyKey.equals("1")? "6 months" : " 2 years";
   String name = scanner.nextLine() ;
   System.out.print("Enter the price for " + name+ " >> ");
   double price = Double.parseDouble(scanner.nextLine());
   System.out.print("Enter the stockLevel for" + name + " >> ");
   int stockLevel = Integer.parseInt(scanner.nextLine());
   System.out.print("Enter the supplier for " + name +" >> ");
   String supplier = scanner.nextLine();
   SaveProduct(code, name, category, warranty, price, stockLevel, supplier);
   
   System.out.println("Product details has been saved successfully");
  }
  public void SearchProduct(Scanner scanner){
      System.out.print("\n Please enter the  product code to search");
      String code = scanner.nextLine();
       
      int index = productCodes.indexOf(code);
      if(index == -1 ){
          System.out.println("The product cannot be located . Invalid Product");
           System.out.println("*************************************************");
      }else{
          System.out.println("\nPRODUCT SEARCH RESULTS");
          System.out.println("***************************************");
          System.out.println("PRODUCT CODE: " + productCodes.get(index));
          System.out.println("PRODUCT NAME: " + productNames.get(index));
          System.out.println("CATEGORY: " + productCategories.get(index));
          System.out.println("WARRANTY: " + productWarranties.get(index));
          System.out.println("PRICE: R" + productPrices.get(index));
          System.out.println("STOCKLEVEL: " + productStockLevels.get(index));
          System.out.println("SUPPLIER: " + productSuppliers.get(index));
          System.out.println("**************************************************");
      }
  }
    public void DeleteProduct(Scanner scanner){
    System.out.print("\nPlease eneter the product code to delete");
    String deleteCode = scanner.nextLine();
    
    int index = productCodes.indexOf(deleteCode);
    if(index == -1){
    System.out.print("The product cannot be located. Invalid Product");
    return;
    }
     System.out.print("Are you sure you want to delete this product? (y/n");
     String confirm = scanner.nextLine();
      
     if(confirm.equalsIgnoreCase("y")){
     removeAt(index);
   System.out.println("Product deleted successfully");
  }else{
         System.out.println("Delete cancelled");
     }
    } 
  public void UpdateProduct(Scanner scanner){
   System.out.print("\nPlease enter the product code to update");
   String code = scanner.nextLine();
    int index = productCodes.indexOf(code);
   if(index == -1){
      System.out.println("The product cannot be located. Invalid product");
      return;
   }
   System.out.println("Product  found: " + productNames.get(index));
   System.out.print("Do  you want to update the warranty? (y) Yes , (n) No: ");
   String updateWarranty = scanner.nextLine();
   if(updateWarranty.equalsIgnoreCase("y")){
       System.out.print("Indicate the new warranty. Enter (1) for 6 months or any key for 2 years");
       String warrantyKey = scanner.nextLine();
       String warranty = warrantyKey.equals("1")? "6 months" : "2 years";
       productWarranties.set(index, warranty);
       System.out.println("Warranty updated.");
   }
   System.out.print("Do you want to update the product price? (y) Yes , (n) No: ");
   String updatePrice = scanner.nextLine();
   if(updatePrice.equalsIgnoreCase("y")){
   System.out.print("Enter the new price for " + productNames.get(index) + " >> ");
   double newPrice = Double.parseDouble(scanner.nextLine());
   productPrices.set(index, newPrice);
    System.out.println("Price updated.");   
   }
   System.out.print("Do you want toupdate the stockLevel? (y) Yes , (n) No: ");
   String updateStock = scanner.nextLine();
   if(updateStock.equalsIgnoreCase("y")){
   System.out.print("Enter the new stockLevelfor " + productNames.get(index) + " >> ");
   int newStock= Integer.parseInt(scanner.nextLine());
   productStockLevels.set(index, newStock);
     System.out.println("StockLevel  updated.");
   }
   System.out.println("Product details has been updated successfully");
  }
  public void PrintReport(){
      System.out.println("\nPRODUCT REPORT");
      System.out.println("======================================================");
      if(productCodes.isEmpty()){
          System.out.println("No products captured yet.");
          return;
      }
      double totalValue = 0;
      double priceSum = 0;
    
        
      for(int i = 0; i< productCodes.size(); i++){
          
          ReportData data = new ReportData();
          data.setProductCode(productCodes.get(i));
          data.setProductName(productNames.get(i));
          data.setProductCategory(productCategories.get(i));
          data.setProductWarranty(productWarranties.get(i));
          data.setProductPrice(productPrices.get(i));
          data.setStockLevels(productStockLevels.get(i));
          data.setProductSupplier(productSuppliers.get(i));
          
       
          System.out.println("-----------------------------------------");
          System.out.println("CODE: " + data.getProductCode());
          System.out.println("NAME: " + data.getProductName());
          System.out.println("CATEGORY: " + data.getProductCategory());
          System.out.println("WARRANTY: " + data.getProductWarranty());
          System.out.println("PRICE: R" + data.getProductPrice());
          System.out.println("QUANTITY: " + data.getProductStockLevel());
          System.out.println("SUPPLIER: " + data.getProductSupplier());
          System.out.println("---------------------------------------------------");
          totalValue += data.getProductPrice()* data.getProductStockLevel();
          priceSum += data.getProductPrice();
          
      }
      System.out.println("--------------------------------------------------------");
      System.out.println("TOTAL PRODUCTs: " + productCodes.size());
      System.out.println("TOTAL STOCK VALUE: R" + totalValue);
      if(productCodes.size() > 0){
       System.out.println("AVERAGE PRODUCT PRICE: R" + (priceSum / productCodes.size()));
      }
          
      System.out.println("===============================================================");
  }
 
  public void ExitApplication(){
     System.out.println("\nThank you for using the application. Goodbye!");
     System.out.print(0);
       }

}
    
  
   
   
   
   
   
       
   

  
   
    
