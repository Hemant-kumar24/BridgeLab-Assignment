package Inheritence;
class vehicle {
    int max_speed;
    String fuel_type;

    vehicle(int max_speed, String fuel_type) {
        this.max_speed = max_speed;
        this.fuel_type = fuel_type;
    }

    void display_info() {
        System.out.println("max speed: " + max_speed + ", fuel type: " + fuel_type);
    }
}

class car extends vehicle {
    int seat_capacity;

    car(int max_speed, String fuel_type, int seat_capacity) {
        super(max_speed, fuel_type);
        this.seat_capacity = seat_capacity;
    }

    void display_info() {
        System.out.println("car -> max speed: " + max_speed + ", fuel type: " + fuel_type + ", seat capacity: " + seat_capacity);
    }
}

class truck extends vehicle {
    int load_capacity;

    truck(int max_speed, String fuel_type, int load_capacity) {
        super(max_speed, fuel_type);
        this.load_capacity = load_capacity;
    }

    void display_info() {
        System.out.println("truck -> max speed: " + max_speed + ", fuel type: " + fuel_type + ", load capacity: " + load_capacity + " tons");
    }
}
class motorcycle extends vehicle {
    boolean has_gear;

    motorcycle(int max_speed, String fuel_type, boolean has_gear) {
        super(max_speed, fuel_type);
        this.has_gear = has_gear;
    }

    void display_info() {
        System.out.println("motorcycle -> max speed: " + max_speed + ", fuel type: " + fuel_type + ", has gear: " + has_gear);
    }
}
public class program03 {
	 public static void main(String[] args) {
	        vehicle v1 = new car(180, "petrol", 5);
	        vehicle v2 = new truck(120, "diesel", 15);
	        vehicle v3 = new motorcycle(100, "petrol", true);

	        vehicle[] vehicles = {v1, v2, v3};

	        for (vehicle v : vehicles) {
	            v.display_info(); 
	        }
	 }
}
