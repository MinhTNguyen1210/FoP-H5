package h05.model;

public class VirtualMemory implements Memory {
    private double costPerGigaByte;
    private char capacity;

    /**
     * Creates a new {@link VirtualMemory} class implements the {@link Memory} interface with the given parameter
     *
     * @param costPerGigaByte  the base price for each gigabyte of allocated memory.
     */
    public  VirtualMemory(double costPerGigaByte){
        this.costPerGigaByte = costPerGigaByte;
        this.capacity = 0;
    }

    /**
     * Retrieves the price of the allocated memory
     *
     * @return    return the price of the allocated memory
     */

    @Override
    public double getPrice() {
        return capacity * costPerGigaByte;
    }

    /**
     * Retrieves the current capacity of the allocated memory.
     *
     * @return    return the current capacity of the allocated memory.
     */
    @Override
    public char getCapacity() {
        return capacity;
    }

    /**
     * Sets the capacity of the allocated memory to the specified value.
     *
     * @param capacity   the new capacity of the allocated memory.
     */
    public void setCapacity(char capacity) {
        this.capacity = capacity;
    }
}
