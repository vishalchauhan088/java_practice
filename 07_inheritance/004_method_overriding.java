/*
TASK: Learn and practice method overriding in Java

LEARNING OBJECTIVES:
- Understand method overriding vs method overloading
- Learn about the @Override annotation
- Practice creating polymorphic behavior
- Understand dynamic method dispatch
- Learn about method signature rules

EXERCISES TO COMPLETE:
1. Create base and derived classes with method overriding
2. Practice with different method signatures
3. Understand polymorphism with method overriding
4. Test the @Override annotation
5. Create complex inheritance hierarchies

HINT: Method overriding allows subclasses to provide specific implementations!
*/

public class MethodOverriding {
    public static void main(String[] args) {
        System.out.println("=== Method Overriding Example ===");
        
        // TODO: YOUR TURN! Implement the classes below
        
        // Task 1: Create the Vehicle class (uncomment and implement)
        /*
        class Vehicle {
            String brand;
            int year;
            
            Vehicle(String brand, int year) {
                this.brand = brand;
                this.year = year;
            }
            
            void move() { 
                System.out.println("Vehicle moves"); 
            }
            
            void displayInfo() {
                System.out.println("Brand: " + brand + ", Year: " + year);
            }
        }
        */
        
        // Task 2: Create the Car class (uncomment and implement)
        /*
        class Car extends Vehicle {
            String model;
            
            Car(String brand, int year, String model) {
                super(brand, year); // Call parent constructor
                this.model = model;
            }
            
            @Override
            void move() { 
                System.out.println("Car moves on roads"); 
            }
            
            @Override
            void displayInfo() {
                super.displayInfo(); // Call parent method
                System.out.println("Model: " + model);
            }
            
            void honk() {
                System.out.println("Car honks!");
            }
        }
        */
        
        // Task 3: Create additional vehicle types (uncomment and implement)
        /*
        class Motorcycle extends Vehicle {
            boolean hasSidecar;
            
            Motorcycle(String brand, int year, boolean hasSidecar) {
                super(brand, year);
                this.hasSidecar = hasSidecar;
            }
            
            @Override
            void move() { 
                System.out.println("Motorcycle moves on two wheels"); 
            }
            
            @Override
            void displayInfo() {
                super.displayInfo();
                System.out.println("Has sidecar: " + hasSidecar);
            }
        }
        
        class Boat extends Vehicle {
            String type; // sailboat, motorboat, etc.
            
            Boat(String brand, int year, String type) {
                super(brand, year);
                this.type = type;
            }
            
            @Override
            void move() { 
                System.out.println("Boat moves on water"); 
            }
            
            @Override
            void displayInfo() {
                super.displayInfo();
                System.out.println("Type: " + type);
            }
        }
        */
        
        // Task 4: Test method overriding (uncomment when ready)
        /*
        System.out.println("=== Testing Method Overriding ===");
        Vehicle v1 = new Vehicle("Generic", 2020);
        Car c1 = new Car("Toyota", 2021, "Camry");
        Motorcycle m1 = new Motorcycle("Honda", 2019, false);
        Boat b1 = new Boat("Yamaha", 2022, "Motorboat");
        
        v1.move();
        c1.move();
        m1.move();
        b1.move();
        */
        
        // Task 5: Demonstrate polymorphism (uncomment when ready)
        /*
        System.out.println("\n=== Polymorphism Demonstration ===");
        Vehicle[] vehicles = {v1, c1, m1, b1};
        
        for (Vehicle vehicle : vehicles) {
            System.out.print(vehicle.brand + ": ");
            vehicle.move(); // Each calls its own version
        }
        */
        
        // Task 6: Test method chaining with super (uncomment when ready)
        /*
        System.out.println("\n=== Method Chaining with Super ===");
        c1.displayInfo(); // This will call both parent and child methods
        m1.displayInfo();
        b1.displayInfo();
        */
        
        // Task 7: Create a method that demonstrates dynamic dispatch
        /*
        System.out.println("\n=== Dynamic Method Dispatch ===");
        public static void testVehicle(Vehicle vehicle) {
            vehicle.move(); // Runtime polymorphism
            vehicle.displayInfo();
        }
        
        testVehicle(new Car("BMW", 2023, "X5"));
        testVehicle(new Motorcycle("Ducati", 2022, true));
        */
        
        // Task 8: Create a class hierarchy with multiple levels
        /*
        System.out.println("\n=== Multi-level Inheritance ===");
        class ElectricCar extends Car {
            int batteryCapacity;
            
            ElectricCar(String brand, int year, String model, int batteryCapacity) {
                super(brand, year, model);
                this.batteryCapacity = batteryCapacity;
            }
            
            @Override
            void move() {
                System.out.println("Electric car moves silently");
            }
            
            @Override
            void displayInfo() {
                super.displayInfo();
                System.out.println("Battery capacity: " + batteryCapacity + " kWh");
            }
        }
        
        ElectricCar ec = new ElectricCar("Tesla", 2023, "Model 3", 75);
        ec.move();
        ec.displayInfo();
        */
    }
}