public class HotDog extends Pizza{

  //Instance variables for the HotDog subclass
  private String condiment;
  private int toppings;

  // no argument Constructor
  public HotDog(){
    super();
    condiment = "ketchup";
    toppings = 2;
  }

  //parameterized constructor
  public HotDog(String flavor, double price, int slices, String condiment, int toppings){
    super(flavor, price, slices);
    this.condiment = condiment;
    this.toppings = toppings;
  }

  //returns the condiment information stored in the instance variable
  public String getCondiment(){
    return condiment;
  }

  //returns the toppings information stored in the instance variable
  public int getToppings(){
    return toppings;
  }

  // Sets the condiment inputted into the Instance Variable
  public void setCondiment(String newCondiment){
    condiment = newCondiment;
  }

  // Sets the toppings inputted into the Instance Variable
  public void setToppings(int newToppings){
    toppings = newToppings;
  }

  // Prints out all information including the information from the Superclass
  public String toString() {
    return super.toString() + "\nCondiment: " + condiment + "\nToppings: " + toppings;
  }

}