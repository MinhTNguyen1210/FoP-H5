package h05.model;

public class PeripheralImpl extends PurchasedComponent implements Peripheral {
    private PeripheralType peripheralType;

    /**
     * Creates a new {@link PeripheralImpl} class extends the {@link PurchasedComponent} class
     * and implements the {@link Peripheral} interface with the given parameters
     *
     * @param peripheralType  the type of the peripheral
     * @param price           the price for the peripheral
     */
    public PeripheralImpl(PeripheralType peripheralType, double price){
        super(price);
        this.peripheralType = peripheralType;
    }

    /**
     * Retrieves the type of the peripheral.
     * @return     return the type of the peripheral.
     */
    @Override
    public PeripheralType getPeripheralType() {
        return peripheralType;
    }
}
