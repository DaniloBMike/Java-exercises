package exerciseOPP.Encapsulation;

public class ParkingLot {

    //Attributes

    private String lotName;
    private int capacity;
    private int occupiedSpots;
    private double hourlyRate;

    //Constructor
    public ParkingLot(String lotName, int capacity, double hourlyRate) {

        this.lotName = lotName;
        this.capacity = capacity;
        this.occupiedSpots = 0;
        this.hourlyRate = hourlyRate;

        if (capacity > 0) {
            this.capacity = capacity;
        }
        else {
            System.out.println("All the spots are full");
            this.capacity = 10;
        }

    }

    


}