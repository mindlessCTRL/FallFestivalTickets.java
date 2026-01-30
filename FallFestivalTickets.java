import java.util.Scanner;
import java.io.*;
import java.util.Random;

//Chapter 4
//Filename: FallFestivalTickets
//Written by: Marcus Lane
//10.15.2025

public class FallFestivalTickets

   {
      public static void main(String[] args) throws IOException
      
         {
            Scanner keyboard = new Scanner(System.in);
            Random rand = new Random();
            
            final double ADULT_PRICE = 8.00;                       // Price of adult ticket   
            final double CHILD_PRICE = 5.00;                       // Price of a child's ticket                               
                                                                                                                                     
            System.out.println("Welcome to the Fall Festival!!"); 
            System.out.println("\nThe festival is open Monday through Friday, 12pm till 8pm.");
            System.out.println("\nTickets are $" + ADULT_PRICE + " for adults and $" + CHILD_PRICE + " for children (under 18).");
            
            char newTicket;                                                              // this is where the loop for a new ticket starts
            int ticketNumber = 1;                                                             
            
            do {
               double adultTicket = 0.0;
               double childTicket = 0.0;
               
               int randomInt = rand.nextInt(1, 10000);
               
                  System.out.print("\nPlease enter your First and Last name: ");
                  String fullName = keyboard.nextLine();
                  while (fullName.trim().isEmpty()) {                                   // small loop for invalid inputs
                        System.out.print("Please enter your First and Last name: ");
                        fullName = keyboard.nextLine();
                        if (fullName.trim().isEmpty()) {
                           System.out.println("Name cannot be empty. Try again!!");
                        }
                  }            
                     
                  System.out.print("Please enter an email address: ");
                  String email = keyboard.nextLine();
                  while (email.trim().isEmpty()) {                                         // small loop for invalid inputs
                     System.out.print("Please enter an email address: ");
                     email = keyboard.nextLine();
                     if (email.trim().isEmpty()) {
                        System.out.println("Email cannot be empty. Try again!!");
                     }
                 }
            
               System.out.print("How many adults? ");                                     // Number of adults prompt
               
               while (!keyboard.hasNextDouble()) {                                         // added loop for invalid inputs
                  System.out.println("Invalid input. Please enter a whole number.");
                  keyboard.next();
                  System.out.print("How many adults? ");
               }
                  
               adultTicket = keyboard.nextDouble();
                           
               if (adultTicket >= 1)                                                      // Calculate how many adults and prompt if/else statement
               {
            
                  char children;                                                          // variable to store the response

                  do{                                                                     // Repeat until user enters 'y' or 'n'
                     System.out.print("Are there any children? (y/n) ");
                     children = Character.toLowerCase(keyboard.next().charAt(0));

                        if (children != 'y' && children != 'n') {
                        System.out.println("Invalid input. Please enter 'y' or 'n'.");
                        }

                     } while (children != 'y' && children != 'n');

                                                                                            // If 'y' was entered, ask for number of children
                        if (children == 'y') {
                              System.out.print("How many children? ");
                              while (!keyboard.hasNextDouble()) {                           // small loop for invalid inputs
                                    System.out.println("Invalid input. Please enter a whole number.");
                                    keyboard.next();
                                   System.out.print("How many children? ");
                             }

                           childTicket = keyboard.nextDouble();
                        }
                     }
               else 
               {
                     System.out.print("Children cannot attend without adult supervision.");
                  }
                                 
             double totalTickets = adultTicket + childTicket;
             double adultsSubtotal = adultTicket * ADULT_PRICE;
             double childrenSubtotal = childTicket * CHILD_PRICE;
             double totalPrice = adultsSubtotal + childrenSubtotal;
             
            FileWriter file = new FileWriter("FallFestivalTicket.txt", true);                  // Declare a FileWriter and PrintWriter object
            PrintWriter outputFile = new PrintWriter(file);           
            
            outputFile.println();
            outputFile.println("Fall Festival Ticket #" + ticketNumber );
            outputFile.println("-------------------------------------");
            outputFile.println("Fall Festival Lottery Number " + randomInt);
            outputFile.println("Customer Name:        " + fullName);
            outputFile.println("Customer Email:       " + email);
            outputFile.println("Number of Adults:       " + adultTicket);
            outputFile.print("Number of Children:     " + childTicket);
            outputFile.printf("\nTotal for Adults:     $%.2f", adultsSubtotal);
            outputFile.printf("\nTotal for Children:    $%.2f", childrenSubtotal);
            outputFile.println("\n-------------------------------------");
            outputFile.printf("\nTotal Tickets:          %.2f", totalTickets);
            outputFile.printf("\nTotal Price:          $%.2f", totalPrice);
            outputFile.println("\n-------------------------------------");
            outputFile.println("\nThank you for attending the Fall Festival!");
            outputFile.println("\nWe look forward to seeing you!");
            
            outputFile.close();
            ticketNumber++;
                        
            do {
               System.out.print("\nGenerate new ticket? (y/n): ");
               newTicket = Character.toLowerCase(keyboard.next().charAt(0));
               keyboard.nextLine();                                                                   
                  if (newTicket != 'y' && newTicket != 'n') {
                     System.out.println("Invalid input. Please enter 'y' or 'n'.");
                  }
            } while (newTicket != 'y' && newTicket != 'n');

         } while (newTicket == 'y');                                                                   // loop for new ticket

      System.out.println("\nThank you for your purchase.");
            
     }
  }
                             
                          

    
               