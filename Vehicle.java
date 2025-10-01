public class Vehicle {
    String name; 
    String engine;
    int horsepower;
    String transmission;
    String color;
    int year;
    String model;
    double price;
    double km;
    String drivefuel;
    String type;
    
    public Vehicle(String name, String engine, String transmission, String color,
                String model, int horsepower, int year, double price, double km,
                String drivefuel, String type) {
        this.name = name;
        this.model = model;
        this.year = year;
        this.price = price;
        this.engine = engine;
        this.transmission = transmission;
        this.color =  color;
        this.horsepower = horsepower;
        this.km = km;
        this.drivefuel = drivefuel;
        this.type = type;
    }
    public String getInformation () {
        return "name: " + name + "\n" +
               "model: " + model + "\n" +
               "Year: " + year + "\n" +
               "engine: " + engine + " " + horsepower + "Hk\n" +
               "transmission: " + transmission + "\n" +
               "Drivefuel: " + drivefuel + "\n" +
               "color: " + color + "\n" +
               "type: " + type + "\n" + 
               "price: " + price + " $\n" +
               "mileage: " + km + " km" ;
    }

    public String getName() {return name;
    
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }
    public int getHorsepower() {
        return horsepower;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public int getYear() {
        return year;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public void setKm(double km) {
        this.km = km;
    }
    public double getKm() {
        return km;
    }

    

}
