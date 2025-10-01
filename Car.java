public class Car extends Vehicle {
    int seats;
    int doors;
    String drivetrain;
    String suspension;

    public Car(String name, String model, int year, String engine, int horsepower,
               String drivefuel, int seats, int doors, String drivetrain,
               String suspension, String transmission, String color, double price,
               double km, String type) {
               super(name, engine, transmission, color, model, horsepower,
                     year, price, km, drivefuel, type);
               this.seats = seats;
               this.doors = doors;
               this.drivetrain = drivetrain;
               this.suspension = suspension;
               }

    


    public String getInformation () {
        return super.getInformation() + "\n" +
               "Drivetrain: " + drivetrain + "\n" +
               "Suspension: " + suspension + "\n" +
               "Doors: " + doors + "\n" +
               "Seats: " + seats + "\n" ;


               
    }

}
