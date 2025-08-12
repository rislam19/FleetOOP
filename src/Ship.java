public abstract class Ship {

    /**
     * @author Rakeen Islam
     * Class: CSC 205
     * @since 2025-06-12
     * Brief Description:
     * This is an abstract class that defines the generic attributes
     * a ship should have, those attributes being the name of the ship
     * and the year it was built.
     */

    private String name;
    private String year;

    /**
     * Constructs Ship objects with specified parameters
     * @param name is the name of the Ship
     * @param year is the year the Ship was built
     */
    public Ship(String name, String year) {
        this.name = name;
        this.year = year;
    }

    /**
     * Sets the name of the ship
     * @param name is the new name being set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the year the ship was built
     * @param year is the new year built being set
     */
    public void setYear(String year) {
        this.year = year;
    }

    /**
     * @return the name of the ship
     */
    public String getName() {
        return name;
    }

    /**
     * @return the year the ship was built
     */
    public String getYear() {
        return year;
    }

    /**
     * Abstract toString method
     * @return a string representation of the ship
     */
    public abstract String toString();
}
