class Car {
    int carId;
    String brand;
    String model;
    String fuelType;
    double price;
 
    // Default constructor
    Car() {
        carId = 101;
        brand = "Toyota";
        model = "Fortuner";
        fuelType = "Diesel";
        price = 3500000;
    }
 
    // Parameterised constructor
    Car(int id, String b, String m, String f, double p) {
        carId = id;
        brand = b;
        model = m;
        fuelType = f;
        price = p;
    }
 
    // Overloaded constructor
    Car(int id, String b, String m) {
        carId = id;
        brand = b;
        model = m;
        fuelType = "Petrol";
        price = 1200000;
    }
 
    void display() {
        System.out.println("Car ID: " + carId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Price: Rs." + price);
        System.out.println("----------------------");
    }
 
    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car(102, "Hyundai", "Creta", "Diesel", 1800000);
        Car c3 = new Car(103, "Tata", "Nexon");
 
        c1.display();
        c2.display();
        c3.display();
    }
}