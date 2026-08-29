/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.extremeitproducts;

/**
 *
 * @author karab
 */
class ReportData {
    private String productCode;
    private String productName;
    private String productCategory;
    private String productWarranty;
    private double productPrice;
    private int productStockLevel;
    private String productSupplier;
    
 public String getProductCode() {
     return productCode;
 }
 public void setProductCode(String code){
     this.productCode = productCode;
     }
   public String getProductName(){
       return productName;
   }  
public void setProductName(String name){
    this.productName = productName;
}
public String getProductCategory(){
    return productCategory;
   }
   public void setProductCategory(String category){
       this.productCategory = category;
        } 
public String getProductWarranty(){
    return productWarranty;
}
public void setProductWarranty(String warranty){
    this.productWarranty = productWarranty;
  }
public double getProductPrice(){
    return productPrice;
}
public void setProductPrice(double price){
    this.productPrice =productPrice;
}
public int getProductStockLevel(){
    return productStockLevel;
}
void setStockLevels(Integer get) {
    this.productStockLevel = productStockLevel;
}
public String getProductSupplier(){
    return productSupplier;
}
public void setProductSupplier(String supplier){
    this.productSupplier = productSupplier;
}

   
}
   