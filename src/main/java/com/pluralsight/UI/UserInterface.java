package com.pluralsight.UI;

import com.pluralsight.product.Drink;
import com.pluralsight.product.GarlicKnots;
import com.pluralsight.product.Pizza;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;

import java.util.Locale;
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
            System.out.print("Please Select: ");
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
                default:
                    System.out.println("Invalid option. Please put an input that's display above.");
                    break;
            }



        }
        stop = false;

        String size = "";

        while (!stop){
            System.out.println("===== What size would you want your pizza? =====");
            System.out.println("Small) 8 inches' ");
            System.out.println("Medium) 12 inches' ");
            System.out.println("Large) 16 inches' ");
            System.out.print("Please select: ");
            String input = scanner.nextLine().toLowerCase();

            switch (input){
                case "small" -> {
                    size = "8";
                    stop = true;
                    break;
                }
                case "medium" -> {
                    size = "12";
                    stop = true;
                    break;
                }
                case "large" -> {
                    size = "16";
                    stop = true;
                    break;
                }
                default -> System.out.println("Invalid option. Please put an input that's display above.");
            }
        }

        stop = false;

        boolean stuffedCrust = false;

        while (!stop){
            System.out.println("===== Would you like stuffed crust? =====");
            System.out.println("Yes or No");
            String choice = scanner.nextLine();

            switch (choice){
                case "Yes" -> {
                    stuffedCrust = true;
                    stop = true;
                    break;
                }
                case "No" -> {
                    stop = true;
                    break;
                }
                default -> System.out.println("Invalid option. Please put an input that's display above.");
            }
        }

        Pizza pizza = new Pizza(crust, size, stuffedCrust);

        selectToppings(pizza);

        order.addProduct(pizza);



    }

    public void selectToppings(Pizza pizza) {

        boolean stop = false;

        while (!stop) {

            System.out.println("===== Toppings Menu =====");
            System.out.println("1) Regular Topping");
            System.out.println("2) Sauce");
            System.out.println("3) Meat");
            System.out.println("4) Cheese");
            System.out.println("0) Done");
            System.out.print("Please Select: ");

            String input = scanner.nextLine();

            switch (input) {

                case "1" -> addRegularTopping(pizza);

                case "2" -> addSauce(pizza);

                case "3" -> addMeat(pizza);

                case "4" -> addCheese(pizza);

                case "0" -> stop = true;

                default ->
                        System.out.println("Invalid option.");
            }
        }
    }

    public void addRegularTopping(Pizza pizza) {

        System.out.println("===== Choose Vegetable =====");
        System.out.println("1) Onions");
        System.out.println("2) Mushrooms");
        System.out.println("3) Bell Peppers");
        System.out.println("4) Olives");
        System.out.print("Please Select: ");

        String choice = scanner.nextLine();

        switch(choice) {

            case "1" ->
                    pizza.addTopping(
                            new RegularTopping("Onions"));

            case "2" ->
                    pizza.addTopping(
                            new RegularTopping("Mushrooms"));

            case "3" ->
                    pizza.addTopping(
                            new RegularTopping("Bell Peppers"));

            case "4" ->
                    pizza.addTopping(
                            new RegularTopping("Olives"));

            default ->
                    System.out.println("Invalid option.");
        }
    }

    public void addSauce(Pizza pizza) {

        System.out.println("===== Choose Sauce =====");
        System.out.println("1) Marinara");
        System.out.println("2) Alfredo");
        System.out.println("3) BBQ");
        System.out.println("Please Select: ");

        String choice = scanner.nextLine();

        switch(choice) {
            case "1" ->
                    pizza.addTopping(new Sauce("Marinara"));

            case "2" ->
                    pizza.addTopping(new Sauce("Alfredo"));

            case "3" ->
                    pizza.addTopping(new Sauce("BBQ"));

            default ->
                    System.out.println("Invalid option.");
        }
    }

    public void addMeat(Pizza pizza) {

        System.out.println("===== Choose Meat =====");
        System.out.println("1) Pepperoni");
        System.out.println("2) Sausage");
        System.out.println("3) Bacon");
        System.out.println("Please Select: ");

        String choice = scanner.nextLine();

        String name = "";

        switch(choice) {
            case "1" -> name = "Pepperoni";
            case "2" -> name = "Sausage";
            case "3" -> name = "Bacon";
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        System.out.print("Extra meat? (yes/no): ");
        boolean extra =
                scanner.nextLine().equalsIgnoreCase("yes");

        pizza.addTopping(new Meat(name, extra));

        System.out.println(name + " added!");
    }

    public void addCheese(Pizza pizza) {

        System.out.println("===== Choose Cheese =====");
        System.out.println("1) Mozzarella");
        System.out.println("2) Cheddar");
        System.out.println("3) Parmesan");

        String choice = scanner.nextLine();

        String name = "";

        switch(choice) {
            case "1" -> name = "Mozzarella";
            case "2" -> name = "Cheddar";
            case "3" -> name = "Parmesan";
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        System.out.print("Extra cheese? (yes/no): ");
        boolean extra =
                scanner.nextLine().equalsIgnoreCase("yes");

        pizza.addTopping(new Cheese(name, extra));

        System.out.println(name + " added!");
    }

    public void addDrink(){
        String size = "";
        boolean stop = false;

        while (!stop) {

            System.out.println("===== What size cup do would you like? =====");
            System.out.println("1) Small");
            System.out.println("2) Medium");
            System.out.println("3) Large");
            System.out.print("Please Select: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1" -> {
                    size = "small";
                    stop = true;
                }
                case "2" -> {
                    size = "medium";
                    stop = true;
                }
                case "3" -> {
                    size = "large";
                    stop = true;
                }
                default ->
                        System.out.println("Invalid option. Please put an input that's display above.");
            }
        }

        stop = false;

        String flavor = "";

        while (!stop){
            System.out.println("===== Choose Drink Size =====");
            System.out.println("1) Cola");
            System.out.println("2) Lemonade");
            System.out.println("3) Iced Tea");
            System.out.println("4) Water");
            System.out.print("Please Select: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1" -> {
                    size = "Cola";
                    stop = true;
                }
                case "2" -> {
                    size = "Lemonade";
                    stop = true;
                }
                case "3" -> {
                    size = "Iced Tea";
                    stop = true;
                }
                case "4" -> {
                    flavor = "Water";
                    stop = true;
                }
                default ->
                        System.out.println("Invalid option. Please put an input that's display above.");
            }
        }

        Drink drink = new Drink(size, flavor);

        order.addProduct(drink);

        System.out.println(flavor + " drink have been added.");
    }

    public void addGarlicKnots(){
        GarlicKnots garlicKnots = new GarlicKnots();

        order.addProduct(garlicKnots);

        System.out.println("Garlic Knots have been added.");
    }

    public void checkout(){
        System.out.println("===== Welcome to checkout =====");

        if(order.isEmpty()) {
            System.out.println("Order is empty.");
            return;
        }

        System.out.println("Total: $" + order.getTotal());
    }

    public void cancelOrder(){
        order = null;
        System.out.println("Order cancelled.");


    }
}








