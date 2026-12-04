package com.pluralsight.UI;

import com.pluralsight.product.Pizza;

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
                    order = new Order();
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
        boolean stop = false;

        String crust = "";

        while (!stop){
            System.out.println("===== What kind of crust would you like? =====");
            System.out.println("1) Thin");
            System.out.println("2) Regular");
            System.out.println("3) Thick");
            System.out.println("4) Cauliflower");
            System.out.println("Please Select: ");
            int input = scanner.nextInt();

            switch (input){
                case 1:
                    crust = "Thin";
                    stop = true;
                    break;
                case 2:
                    crust = "Regular";
                    stop = true;
                    break;
                case 3:
                    crust = "Thick";
                    stop = true;
                    break;
                case 4:
                    crust = "Cauliflower";
                    stop = true;
                    break;
            }

            stop = false;

            String size = "";

            while (!stop){
                System.out.println("===== What size would you want your pizza? =====");
                System.out.println("Small) 8 inches' ");
                System.out.println("Medium) 12 inches' ");
                System.out.println("Large) 16 inches' ");
                String choice = scanner.nextLine();

                switch (choice){
                    case "Small" -> {
                        size = "8";
                        stop = true;
                        break;
                    }
                    case "Medium" -> {
                        size = "12";
                        stop = true;
                        break;
                    }
                    case "Large" -> {
                        size = "16";
                        stop = true;
                        break;
                    }
                }
            }


        }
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




