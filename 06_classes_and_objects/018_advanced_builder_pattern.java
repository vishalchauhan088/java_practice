/*
Advanced: Implement builder pattern for object creation.
Generalized concept: Builder pattern simplifies construction of complex objects.
*/

class Car {
    private String brand;
    private int year;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.year = builder.year;
    }

    public static class Builder {
        private String brand;
        private int year;

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }
        public Builder setYear(int year) {
            this.year = year;
            return this;
        }
        public Car build() {
            return new Car(this);
        }
    }

    public String toString() {
        return brand + " (" + year + ")";
    }
}

public class AdvancedBuilderPattern {
    public static void main(String[] args) {
        Car car = new Car.Builder().setBrand("Tesla").setYear(2022).build();
        System.out.println(car);
    }
}