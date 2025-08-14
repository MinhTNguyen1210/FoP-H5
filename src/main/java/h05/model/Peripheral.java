package h05.model;

/**
 * Creates a new {@link Peripheral} interface extends the {@link Component} interface.
 */
public interface Peripheral extends Component {
    /**
     * Retrieves the types of the peripheral.
     * @return the types of the peripheral.
     */
    PeripheralType getPeripheralType();
}
