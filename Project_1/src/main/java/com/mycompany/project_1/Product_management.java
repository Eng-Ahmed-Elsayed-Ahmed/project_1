
package com.mycompany.project_1;

import java.util.Scanner;
import java.util.ArrayList;
public class Product_management {
    private String name;
    private double price;
    private int quantity;
    Scanner scan = new Scanner(System.in);
   // ArrayList<String> save_Produc = new ArrayList<>();
    public Product_management(String n, double p, int q){
        this.name = n;
        this.price = p;
        this.quantity = q;
    }
    public String Name()
    {
        return name;
    }
   
   
    public void Print()
    {
        System.out.println("Details of product : name: "+ name + "_  price: "+ price + "$_  quantity: "+quantity);
    }
    
    public void add(int number)
    {
        if(quantity < number)
        quantity -= 1;
        else if(quantity >= number)
        {
            System.out.println("Not enough");
        }
    }
    
    public double price()
    {
        return price;
    }
    
    
    
}
