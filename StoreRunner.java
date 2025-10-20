import java.util.Scanner;

public class StoreRunner {
  public static void main(String[] args) {

    // Creates a Scanner object - feel free to delete if not using!\
  /*
  creates objects for each class
  Pizza
  Burger
  HotDog
  */
    Scanner input = new Scanner(System.in);
    Pizza pizza = new Pizza();
    Burger burger = new Burger("Beef", 12.99, 8, "Large", true);
    HotDog hotdog = new HotDog("Classic", 5.99, 1, "ketchup", 2);

    /*
Uses scanner input to enable to user to add their flavor of pizza
      */
    System.out.print("What flavor of pizza would you like? ");
    String newFlavor = input.nextLine();
    //sets the input into pizza object
    pizza.setFlavor(newFlavor);
    //Does the same for the burger and also asks for cheese
    System.out.print("What flavor of burger would you like? ");
    String newBurger = input.nextLine();
    burger.setFlavor(newBurger);
    
    System.out.print("Do you want cheese true or false? ");
    boolean newCheese = input.nextBoolean();
    burger.setCheese(newCheese);

   //Same thing for HotDog with flavor and how many toppings 
    System.out.print("What flavor of hotdog do you want for your hotdog? ");
    String newHotDog = input.next();

    hotdog.setFlavor(newHotDog);
    
    
    System.out.print("What kind of condiment do you want? ");
    String newCondiment = input.next();

    hotdog.setCondiment(newCondiment);

    System.out.print("How many toppings do you want? ");
    int newToppings = input.nextInt();

    hotdog.setToppings(newToppings);

    System.out.println();
/*
prints out each objects information into the console
Starting with Pizza
THen Burger
And Lastly HotDog
  */
    System.out.println("Pizza");
    System.out.println("----------------");
    System.out.println(pizza);
    System.out.println();

    System.out.println("Burger");
    System.out.println("----------------");
    System.out.println(burger);
    System.out.println();
    
    System.out.println("HotDog");
    System.out.println("----------------");
    
    System.out.println(hotdog);
    
  }
}
