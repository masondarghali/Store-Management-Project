public class Burger extends Pizza{

  //Instance Variable Burger Add-ons
  private String size;
  private boolean cheese;

  //No argument Constructor
  public Burger(){
    super();
    size = "medium";
    cheese = true; 
  }

  // Parameterized constructor
  public Burger(String flavor, double price, int slices, String size, boolean cheese){
    super(flavor, price, slices);
    this.size = size;
    this.cheese = cheese;
  }

  //returns the size information stored in the instance variable
  public String getSize(){
    return size;
  }

  //returns the cheese information stored in the instance variable
  public boolean getCheese(){
    return cheese;
  }

  // Sets the cheese inputted into the Instance Variable
  public void setCheese(boolean newCheese){
    cheese = newCheese;
  }

  // Sets the size inputted into the Instance Variable
  public void setSize(String newSize){
    size = newSize;
  }

  //toString method that also includes the information from the Pizza class.
  public String toString() {
    return super.toString() + "\nSize: " + size + "\nCheese: " + cheese;
  }

}
