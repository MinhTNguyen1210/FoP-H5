package h05.model;

public class MemoryImpl extends PurchasedComponent implements Memory {
    private char capacity;

    /**
     * Creates a new {@link MemoryImpl} class extends the {@link  PurchasedComponent} class
     * and implements the {@link Memory} interface with the given parameters
     *
     * @param capacity the capacity of the memory in GigaBytes.
     * @param price    the price for the memory.
     */

    public MemoryImpl(char capacity, double price) {
        super(price);
        this.capacity = capacity;
    }

    /**
     * retrieves the capacity of the memory in GigaBytes.
     * @return  return the capacity of the memory in GigaBytes.
     */
    @Override
    public char getCapacity() {
        return capacity;
    }
}
