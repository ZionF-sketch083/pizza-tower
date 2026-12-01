package com.pluralsight.UI;

import java.util.Scanner;

public class UserInterface {
    private Order order;
    private Scanner scanner;

    public UserInterface(){
        scanner = new Scanner(System.in);
    }

    public void displayHomeScreen(){

        boolean stop = false;

        while (!stop){
            System.out.println("===== Welcome to Pizza Tower =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Your Input: ");
            String input = scanner.nextLine();

            switch (input){
                case "1" -> {
                    displayOrderScreen();
                    break;
                }

                case "0" -> {
                    stop = true;
                    break;
                }

                default -> System.out.println("Invalid option. Please put an input that's display above.");
            }


        }
    }

    public void displayOrderScreen(){

    }

    public void addPizza(){

    }

    public void addDrink(){

    }

    public void addGarlicKnots(){

    }

    public void checkout(){

    }

    public void cancelOrder(){

    }
}
