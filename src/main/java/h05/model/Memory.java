package h05.model;

/**
 * Creates a new {@link Memory} interface entends the {@link Component} interface.
 */
public interface Memory extends Component {
    /**
     * Retrieves the capacity of the memory in GigaBytes.
     * @return   return the capacity of the memory in GigaBytes.
     */
    char getCapacity();
}
