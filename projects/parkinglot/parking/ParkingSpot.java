package projects.parkinglot.parking;

/**
 * ParkingSpot
 */
public class ParkingSpot {
    private final int id;
    private final ParkingFloor floor;
    private final VehicleTypeEnum type;
    
    public ParkingSpot(int id, VehicleTypeEnum vehicleType, ParkingFloor floor){
        this.id = id;
        this.type = vehicleType;
        this.floor = floor;
    }

    public int getId() {
        return this.id;
    }

    public VehicleTypeEnum getType() {
        return this.type;
    }

    public ParkingFloor getFloor() {
        return this.floor;
    }
}
