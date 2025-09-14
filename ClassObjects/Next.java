



class Car {
    // Properties
    String brand;
    int speed;

    // Constructor
    Car(String brandName, int carSpeed) {
        brand = brandName;
        speed = carSpeed;
    }

    // Method
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}


public class Next {

    public static void main(String [] args) {
        // Creating objects
        Car car1 = new Car("Tesla", 200);
        Car car2 = new Car("BMW", 180);

        // Calling methods on objects
        car1.displayInfo();
        car2.displayInfo();
    }
}

    
    

