package h05.model;

/**
 * Creates a new {@link CPU} interface extends the {@link Component} interface.
 * Retrieves the specific characteristics of the CPU (socket, number of cores, frequency).
 */
public interface CPU extends Component{
    /**
     * retrieves the specific socket of the CPU.
     * @return   return the specific socket of CPU.
     */
    Socket getSocket();

    /**
     * retrieves the number of cores in CPU.
     * @return  return the number of cores in CPU.
     */
    int getNumberOfCores();

    /**
     * retrieves the frequency of the CPU.
     * @return  return the frequency of the CPU.
     */
    double getFrequency();
}
