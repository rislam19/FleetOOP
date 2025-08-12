public class CargoShip extends Ship {

    /**
     * @author Rakeen Islam
     * Class: CSC 205
     * @since 2025-06-12
     * Brief Description:
     * This is a subclass the Ship.java which creates
     * a cargo ship. The toString method is overridden
     * to include capacity.
     */

    private int capacity;

    /**
     * Constructs CargoShip objects with specified parameters
     * @param name is the name of the CargoShip
     * @param year is the year the CargoShip was built
     * @param capacity is the max amount of cargo the CargoShip can hold in tonnage
     */
    public CargoShip(String name, String year, int capacity) {
        super(name, year);
        this.capacity = capacity;
    }

    /**
     * @param capacity of the CargoShip is being set
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * @return the set capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * @return a String representation of CargoShip
     */
    @Override
    public String toString() {
        return "[Name: " + getName() + ", Year built: " +
                getYear() + " , Cargo capacity: " + getCapacity() + " tons]";
    }

}
