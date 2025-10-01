public class Motorcycle extends Vehicle {
    public int engineSize;
    public String motorcycleType;

    public Motorcycle(String name, String engine,  int engineSize, String transmission, String color,
                String model, int horsepower, int year, double price, double km,
                String drivefuel, String type, String motorcycleType) {
                

                
                super(name, engine,  transmission,  color,
                 model,  horsepower,  year,  price,  km,
                 drivefuel,  type);
                this.engineSize = engineSize;
                this.type = type;
            }
    @Override
    public String getInformation() {
        return super.getInformation() +
            "\nEngine Size:" + engineSize + "cc" + "\n" +
            "\nmotorcycleType:" + motorcycleType + "\n" ;
    }


}
