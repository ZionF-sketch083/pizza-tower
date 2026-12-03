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

        boolean stop = false;

        while (!stop){
            System.out.println("===== What would you like to order? =====");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Your Input: ");
            String input = scanner.nextLine();

            switch (input){
                case "1" -> {
                    addPizza();
                    break;
                }

                case "2" -> {
                    addDrink();
                    break;
                }

                case "3" -> {
                    addGarlicKnots();
                    break;
                }

                case "4" -> {
                    checkout();
                    break;
                }

                case "0" -> {
                    cancelOrder();
                    stop = true;
                    break;
                }

                default -> System.out.println("Invalid option. Please put an input that's display above.");
            }
    }



    }

    public void addPizza(){
        System.out.println("What kind of crust would you like?");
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




