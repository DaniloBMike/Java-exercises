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

    //GETs

    public String getLOtName() {
        return this.lotName;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public int getOccupiedSpots() {
        return this.occupiedSpots;
    }

    public double getHourlyRate() {
        return this.hourlyRate;
    }

    //SET

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate <= 0) {
            System.out.println("Hourly Rate invalid");
        }
    }

    //Methods

    public boolean isFull() {
       return (occupiedSpots >= capacity);
    }

    public int freeSpots() {
        return this.capacity - occupiedSpots;
    }

    public boolean carEnters() {
        if (!isFull()) {
            occupiedSpots++;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean carLeaves() {
        if (occupiedSpots > 0) {
            occupiedSpots--;
            return true;
        }
        else {
            return false;
        }
    }

    public double occupancyPercentage() {
       return (double) occupiedSpots / capacity * 100;

    }

    public void showStatus() {
        System.out.println("Parking lot Name " + this.lotName);
        System.out.println("No parking lots available " + isFull());
        System.out.println("Free spots " + freeSpots());
        System.out.println("Percentage of occupied spots " + (int) getOccupiedSpots() + ("&"));

        if (isFull()) {
            System.out.println("Full");
        }
        else {
            System.out.println("Spots available");
        }
    }
}