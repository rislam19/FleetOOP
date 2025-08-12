import java.util.ArrayList;

public class ShipTester {

    /**
     * @author Rakeen Islam
     * Class: CSC 205
     * @since 2025-06-12
     * Brief Description:
     * Tests the implementation of the Ship, CruiseShip, and
     * CargoShip classes.
     */

    public static void main(String[] args) {

        /**
         * Creates an array of Ship objects and displays
         * results using an enhanced for loop
          */

    Ship[] ships = new Ship[3];

    ships[0] = new CruiseShip("Disney Magic", "1998", 2400);
    ships[1] = new CargoShip("Black Pearl", "1800", 50000);
    ships[2] = new CruiseShip("Norwegian", "1999", 3000);

    for (Ship ship : ships) {
        System.out.println("---------------------------------------------------------------------");
        System.out.println(ship.toString());
    }

        /**
         * Creates an ArrayList of Ship objects, displaying
         * results using an enhanced for loop
         */

    ArrayList<Ship> shipList = new ArrayList<>();
    shipList.add(new CruiseShip("Disney Magic", "1998", 2400));
    shipList.add(new CargoShip("Black Pearl", "1800", 50000));
    shipList.add(new CruiseShip("Norwegian", "1999", 3000));

    System.out.println("---------------------------------------------------------------------");
    System.out.println("Using ArrayList");
    System.out.println();

    for (Ship ship : shipList) {
        System.out.println("---------------------------------------------------------------------");
        System.out.println(ship.toString());
    }

    System.out.println("---------------------------------------------------------------------");

    }

}
