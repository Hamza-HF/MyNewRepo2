import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    public void run(){

    }
    
    
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        // Create vehicle here
        vehicles.add(new Car("Mercedes", "E 63 AMG W212", 2015,
                             "V8 5.5L 900Nm",550, "Petrol",
                             5, 4, "4 Matic", "Hydraulic",
                             "Automatic 7 Speed","Black", 55000,
                             80000, "Sedan"));

        vehicles.add(new Car("Bmw", "M5 G30", 2019, "V8 4.4L 750 Nm",
                             600, "Gasoline", 5, 4,
                             "AWD", "Hydraulic",
                             "Automatic 8 Speed", "Midnight blue", 80000,
                             20000, "Sedan"));

        vehicles.add(new Car("Audi", "RS6 C8", 2020, "V8 4.0L 850 Nm",
                             630, "Petrol", 5, 4,
                             "AWD", "Air Suspension",
                             "Automatic 8 Speed", "Red", 150000,
                             30000, "Station wagon"));

        vehicles.add(new Motorcycle("Kawasaki", "4 Cylinder 16 Valve liquid-cooled",
                                    948, "Manual 6 shift", "Black",
                                    "Z900",123, 2025, 25000.0, 0.0,
                                    "petrol", "2 wheeler", "sport"));

        vehicles.add(new Motorcycle("Harley-Davidson", "4 Cylinder 16 Valve Air-Cooled",
                                    883, "Manual 5 shift", "Blue",
                                    "XL883N Iron",50, 2015, 10000,
                                    0.0,"petrol", "2 wheeler 25.7 inches",
                                    "Harley"));

        vehicles.add(new Motorcycle("Yamaha", "4 Cylinder liquid-cooled 114 Nm",
                                    1000, "Manual 6 shift", "Black",
                                    "R1",200, 2025, 29000, 0.0,
                                    "petrol", "2 wheeler", "Race"));

        vehicles.add(new Motorcycle("MV Agusta", "4 Cylinder 16 Valve liquid-cooled",
                                    998, "Manual 6 shift Cassette",
                                    "Silver", "Brutale 1000 RR",205,
                                    2022, 30000, 0.0, "petrol",
                                    "2 wheeler", "Naked"));

             
        
        boolean running = true;

        while (running) {
            System.out.println("\n=== VEHICLE PERSONAL ===");
            System.out.println("1. Add Car");
            System.out.println("2. Add Motorcycle");
            System.out.println("3. Show All Vehicles");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    addCar();
                    break;
                case 2:
                    addMotorcycle();
                    break;
                case 3:
                    showAllVehicles();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();

    }

    private static void addCar() {
        System.out.println("\n--- ADD NEW CAR ---");

        System.out.print("Brand: ");
        String name = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Year: ");
        int year = scanner.nextInt();

        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Engine: ");
        String engine = scanner.nextLine();

        System.out.print("Horsepower: ");
        int hp = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Transmission: ");
        String transmission = scanner.nextLine();

        System.out.print("Color: ");
        String color = scanner.nextLine();

        System.out.print("Mileage (km): ");
        double km = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Fuel: ");
        String drivefuel = scanner.nextLine();

        System.out.print("Car Type: ");
        String type = scanner.nextLine();

        System.out.print("Seats: ");
        int seats = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Doors: ");
        int doors = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Drivetrain: ");
        String drivetrain = scanner.nextLine();

        System.out.print("Suspension: ");
        String suspension = scanner.nextLine();


        Car car = new Car(name, model, year, engine, hp, drivefuel, seats, doors,
                          drivetrain, suspension, transmission, color, price, km, type);


        vehicles.add(car);
        System.out.println("New Car added successfully");
    }

    private static void addMotorcycle() {
        System.out.println("\n--- ADD NEW MOTORCYCLE ---");

        System.out.print("Brand: ");
        String name = scanner.nextLine();

        System.out.print("Engine: ");
        String engine = scanner.nextLine();

        System.out.print("Engine Size (cc): ");
        int engineSize = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Transmission: ");
        String transmission = scanner.nextLine();

        System.out.print("Color: ");
        String color = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Horsepower: ");
        int horsepower = scanner.nextInt();

        System.out.print("Year: ");
        int year = scanner.nextInt();

        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Km: ");
        int km = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Drivefuel: ");
        String drivefuel = scanner.nextLine();

        System.out.print("Type: ");
        String type = scanner.nextLine();

        System.out.print("Motorcycletype: (Sport,Cruiser,Naked)");
        String motorcycleType = scanner.nextLine();

        Motorcycle bike = new Motorcycle(name, engine, engineSize, transmission, color, model,
                                         horsepower, year, price, km, drivefuel, type,
                                         motorcycleType);

        vehicles.add(bike);
        System.out.println("New Motorcycle added successfully");
    }

    private static void showAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println(" You have No vehicles registered.");
            return;
        }

        System.out.println("\nHow would you like to sort the vechicles?");
        System.out.println("1. By name from (A to Z)");
        System.out.println("2. By price from (low to high)");
        System.out.println("3. By horsepower from (low to high)");
        System.out.println("4. By year from (low to high)");
        System.out.println("Chose option");

        int sortChoice = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Vehicle> sortedList = new ArrayList<>(vehicles);

        switch (sortChoice) {
            case 1:
                bubbleSortByName(sortedList);
                break;
            case 2:
                bubbleSortByPrice(sortedList);
                break;
            case 3:
                bubbleSortByHorsepower(sortedList);
                break;
            case 4:
                bubbleSortByYear(sortedList);
                break;
            default:
                System.out.println("Invalid choice, showing unsorted list");
        }

        
        System.out.println("\n--- ALL VEHICLES ---");
        for (int i = 0; i < sortedList.size(); i++) {
            Vehicle vehicle = sortedList.get(i);
            System.out.println("\nVehicle #" + (i + 1));

            if (vehicle instanceof Car) {

                System.out.println("Type: Car");
                System.out.println(vehicle.getInformation());
            } else if (vehicle instanceof Motorcycle) {
                Motorcycle motorcycle = (Motorcycle) vehicle;
                System.out.println("Type: Motorcycle");
                System.out.println(motorcycle.getInformation());
            }

            System.out.println("-------------------");

       
        }
    }
    public static void bubbleSortByName(ArrayList<Vehicle> list) {
            int n = list.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {

                    if (list.get(j).getName().compareToIgnoreCase(list.get(j+1).getName()) > 0) {
                        Vehicle temp = list.get(j);
                        list.set(j, list.get(j + 1));
                        list.set(j + 1, temp);
                    }
                }
            }
        }
    
    public static void bubbleSortByPrice(ArrayList<Vehicle> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getPrice() > list.get(j+1).getPrice()) {
                    Vehicle temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public static void bubbleSortByHorsepower(ArrayList<Vehicle> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getHorsepower() > list.get(j+1).getHorsepower()) {
                    Vehicle temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

     public static void bubbleSortByYear(ArrayList<Vehicle> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).getYear() > list.get(j+1).getYear()) {
                    Vehicle temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}
