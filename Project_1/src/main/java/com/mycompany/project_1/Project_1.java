/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project_1;
import java.util.Scanner;
import java.util.ArrayList;
public class Project_1 {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        ArrayList<Product_management> Save_product = new ArrayList<>();
        ArrayList<Product_management> Save_shopping = new ArrayList<>();
        Product_management p1 = new Product_management("The fall Risk",1.99,20);
      
        Product_management p2 = new Product_management("The union street Bakery",5.99,10);
     Product_management p3 = new Product_management("A Happy Marriage",4.99,5);
     Product_management p4 = new Product_management("The Answer is No: A short story",1.99,10);
     Product_management p5 = new Product_management("No More Yesterdays",5.99,17);
     Product_management p6 = new Product_management("Days 107",30,5);
     Product_management p7 = new Product_management("Last Seen",4.99,23);
     Product_management p8 = new Product_management("The Conditions of will",7.39,12);
        Save_product.add(p1);
        Save_product.add(p2);
        Save_product.add(p3);
        Save_product.add(p4);
        Save_product.add(p5);
        Save_product.add(p6);
        Save_product.add(p7);
        Save_product.add(p8);
          int number;
        System.out.println("Type the name of the product you are looking for by pressing 1 or press 2 to view all product");
        int search = scan.nextInt();
        scan.nextLine();
        if(search == 2)
        {
            for(int i=0; i<Save_product.size();i++)
            {
                System.out.print((i+1)+"- ");
                Save_product.get(i).Print();
                
            }
            while(true)
            {
            System.out.println("Choose the product you want to add to your shopping cart");
            int choose = scan.nextInt();
          //   int number;
                   
            switch(choose)
            {
                case 1:
                   System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                    Save_product.get(0).add(number);
                    Save_shopping.add(Save_product.get(0));
                    
                    break;
                case 2:
                      System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                    Save_product.get(1).add(number);
                    Save_shopping.add(Save_product.get(1));
                    break;
                  case 3:
                        System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                      Save_product.get(2).add(number);
                    Save_shopping.add(Save_product.get(2));
                    break;
                 case 4:
                       System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                     Save_product.get(3).add(number);
                    Save_shopping.add(Save_product.get(3));
                    break;
                 case 5:
                       System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                     Save_product.get(4).add(number);
                    Save_shopping.add(Save_product.get(4));
                    break;
                     case 6:
                           System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                         Save_product.get(5).add(number);
                    Save_shopping.add(Save_product.get(5));
                    break;
                     case 7:
                           System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                         Save_product.get(6).add(number);
                    Save_shopping.add(Save_product.get(6));
                    break;
                     case 8:
                           System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                         Save_product.get(7).add(number);
                    Save_shopping.add(Save_product.get(7));
                    break;
                     default:
                         System.out.println("Enter choose again: ");
                break;
                
             
                 
            }
                System.out.println("the product has been added to the shopping cart");
                 System.out.println("1-Yes\n2_No");
                 int ent = scan.nextInt();
                 if(ent ==1)
                 {
                    continue;
                 }
                 else break;
            
            }
        }
      
           else if(search == 1)
            {
                while(true)
                {
                    boolean found = false;
                System.out.println("Enter the name of the product you are looking for ");
                String name = scan.nextLine();
               // scan.nextLine();
                for(int j=0; j<Save_product.size(); j++)
                {
                  
                    if(name.equals(Save_product.get(j).Name()) ) 
                            
                    {
                        Save_product.get(j).Print();
                        System.out.println("Do you want to add this product to your shopping cart?");
                 System.out.println("1_Yes\n2_No");
                 int select= scan.nextInt();
                 scan.nextLine();
                 if(select ==1)
                 {
                       System.out.println("enter the number ");
                  number = scan.nextInt();
                  scan.nextLine();
                  Save_product.get(j).add(number);
                  Save_shopping.add(Save_product.get(j));
                  System.out.println("Do you want to add another product");
                  System.out.println("1_Yes\n2_No");
                  int input = scan.nextInt();
                  scan.nextLine();
                  if(input == 1 )
                  {
                     continue;
                  }
                  else {break;}
                 }
                 else if(select == 2)
                 {
                     System.out.println("Okay, but are you looking for somthing else");
                     System.out.println("1_Yes\n2_No");
                     int inp = scan.nextInt();
                     scan.nextLine();
                     if(inp == 1)
                     {
                         System.out.println("Type what you are looking for: ");
                         continue;
                     }
                     else
                     {
                         System.out.println("Thank you");
                         break;
                     }
                 }
                    }
                    break;
                }
                
               // System.out.println("The product you are looking for is not available.");
                 System.out.println("are you looking for somthing else");
                 System.out.println("1_Yes\n2_No");
                 int sec = scan.nextInt();
                 scan.nextLine();
                 if(sec == 1)
                 {
                continue;   
                }
                 else 
                 {
                     break;
                 }
                
                
                
                }
            }
        
        System.out.println("Shopping cart contents: ");
        for(int i=0; i<Save_shopping.size(); i++)
        {
            System.out.println("Name: "+Save_shopping.get(i).Name()+" price: "+Save_shopping.get(i).price());
           
        }
        System.out.println("Do you remove product?");
        System.out.println("1_Yes\n2_No");
        int remove = scan.nextInt();
        scan.nextLine();
        if(remove == 1)
        {
            while(true)
            {
        System.out.print("enter name product ");
        String name_rem = scan.nextLine();
        for(int i=0; i<Save_shopping.size(); i++)
        {
            if(name_rem.equals(Save_shopping.get(i).Name()))
            {
                Save_shopping.remove(Save_shopping.get(i));
            }
        }
        System.out.println("Do you remove another product");
        System.out.println("1-Yes\n2-No");
        int inp= scan.nextInt();
        scan.nextLine();
        if(inp == 1 ) continue;
        else break;
            }
        }
        else System.out.println("Okay");
        
         for(int i=0; i<Save_shopping.size(); i++)
        {
            System.out.println("Name: "+Save_shopping.get(i).Name()+" price: "+Save_shopping.get(i).price());
           
        }
        
        
        
        
        
        double price = 0;
        for(int i=0; i<Save_shopping.size();i++)
        {
            price += Save_shopping.get(i).price(); 
        }
        
        
        
        
        System.out.print("Total price : ");
       System.out.println(price);
       
       
       
    }
}
