public class Car{
    String brand;
    String color;
    int price;

     public void displayDetails(){
        System.out.println("car's brand: "+brand);
        System.out.println("car's color: "+color);
        System.out.println("car's price: "+price);

   }


   public static void main(String[]args){
    Car car1=new Car();
    car1.brand="toyoto";
    car1.color="blue";
    car1.price=200000;

    Car car2=new Car();
    car2.brand="hyundai";
    car2.color="black";
    car2.price=30000;

    car1.displayDetails();
    car2.displayDetails();
   }
}