import com.sindhuja.lld.nullobjectpattern.Vehicle;
import com.sindhuja.lld.nullobjectpattern.VehicleFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Vehicle vehicle = VehicleFactory.getVehicleObject("Bike");
        printVehicleDetails(vehicle);
    }

    private static void printVehicleDetails(Vehicle vehicle){

            System.out.println("Seating Capacity:" + vehicle.getSeatingCapacity());
            System.out.println("Fuel Tank Capacity:" + vehicle.getTankCapacity());

    }
}