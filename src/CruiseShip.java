public class CruiseShip extends Ship {

    /**
     * @author Rakeen Islam
     * Class: CSC 205
     * @since 2025-06-12
     * Brief Description:
     * This is a subclass of Ship.java which creates
     * a cruise ship. The toString method is overridden
     * to include occupancy.
     */

    private int occupancy;

    /**
     * Constructs CruiseShip objects with specified parameters
     * @param name is the name of the CruiseShip
     * @param year is the year the CruiseShip was built
     * @param occupancy is the max number of passengers the CruiseShip
     */
    public CruiseShip(String name, String year, int occupancy) {
        super(name, year);
        this.occupancy = occupancy;
    }

    /**
     * Sets the occupancy of the CruiseShip
     * @param occupancy is the max number of passengers being set
     */
    public void setOccupancy(int occupancy) {
        this.occupancy = occupancy;
    }

    /**
     * @return the set occupancy
     */
    public int getOccupancy() {
        return this.occupancy;
    }

    /**
     * @return a string representation of the CruiseShip
     */
    @Override
    public String toString() {
        return "[Name: " + getName() + ", Year built: " + getYear() +
                " , Maximum passengers: " + occupancy + "]";
    }

}
