package exerciseOPP.Encapsulation;

public class ParkingLotRegister {
    public static void main(String[] args) {


        //Constructor

        //Lot Client 01

        ParkingLot lot01 = new ParkingLot("Piramide Shopping", 3,10);

        for (int i = 1; i <= 4; i++);

        if (lot01.carEnters()) {
            System.out.println("Car entered");
        }
        else {
            System.out.println("Lot is full");
        }

        if (lot01.carLeaves()) {
            System.out.println("Warning! the car left");
        }
        else {
            System.out.println("The parking lot is empty ");
        }

        //Lot Client 02

        ParkingLot lot02 = new ParkingLot("Mag Shopping",100,12);

        for (int i = 1; i <= 25; i++);

        if (lot02.carEnters()) {
            System.out.println("Car free to entered");
        }
        else {
            System.out.println("Lot is full");
        }

        if (lot02.carLeaves()) {
            System.out.println("Warning! the car left");
        }
        else {
            System.out.println("");
        }

    }

}
