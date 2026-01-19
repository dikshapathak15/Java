package ClassAndObject;
 class Motor{
  int noOfWheels;
  String color;
  float maxSpeed;
  float currentFuelInLitres;
  int noOfSeats;

  public void drive(){
    System.out.println("Car is driving");
    currentFuelInLitres--;
  }

  public void addFuel(float fuel){
    currentFuelInLitres += fuel;
  }
  public float getCurrentFuelLevel(){
    return currentFuelInLitres;
  }
}
public class Car{
    public static void main(String[] args) {
      Motor car1 = new Motor();
      car1.drive();
    }
}