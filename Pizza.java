/*
 * Represents a pizza that can be sold at a restaurant
 */
public class Pizza {

  /* ------------------------------ TO DO ------------------------------
   * ✅ Declare instance variables for the flavor, price, and slices of a pizza.
   * -------------------------------------------------------------------
   */
  //declares Instance Variables 
  private String flavor;
  private double price;
  private int slices;

  //no argument constructor
  public Pizza(){
    this("Pepperoni", 12.99, 8);
  }

  //Parameterized Constructor 
  public Pizza(String flavor, double price, int slices){
    this.flavor = flavor;
    this.price = price;
    this.slices = slices;
  }

  //returns the flavor information stored in the instance variable
  public String getFlavor(){
    return flavor;
  }

  //returns the price information stored in the instance variable
  public double getPrice(){
    return price;
  }

  //returns the slices information stored in the instance variable
  public int getSlices(){
    return slices;
  }

  //Sets the flavor inputted into the Instance Variable
  public void setFlavor(String newFlavor){
    flavor = newFlavor;
  }

  //Sets the price inputted into the Instance Variable
  public void setPrice(double newPrice){
    price = newPrice;
  }

  //Sets the slices inputted into the Instance Variable
  public void setSlices(int newSlices){
    slices = newSlices;
  }

  //toString method to print out the information into the Console
  public String toString(){
    return "Flavor: " + flavor + "\nPrice: " + price + "\nSlices: " + slices;
  }

}
