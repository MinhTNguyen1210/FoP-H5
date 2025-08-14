package h05.model;

public class CPUImpl extends PurchasedComponent implements CPU {
    private Socket socket;
    private int numOfCores;
    private double frequency;

    /**
     * Creates a new {@link CPUImpl} class extends the {@link PurchasedComponent} class
     * and implements the {@link  CPU} interface with the given parameters.
     *
     * @param socket  the specific socket of the CPU
     * @param numOfCores  the number of cores in CPU
     * @param frequency  the frequency of the CPU
     * @param price  the price for the CPU
     */

    public CPUImpl(Socket socket, int numOfCores, double frequency, double price){
        super(price);
        this.socket = socket;
        this.numOfCores = numOfCores;
        this.frequency = frequency;
    }

    /**
     * Retrieves the specific socket of the CPU.
     * @return the specific socket of the CPU.
     */
    @Override
    public Socket getSocket() {
        return socket;
    }

    /**
     * Retrieves the number of cores in the CPU.
     * @return the number of cores in the CPU.
     */
    public int getNumberOfCores() {
        return numOfCores;
    }

    /**
     * Retrieves the frequency of the CPU.
     * @return the frequency of the CPU.
     */
    @Override
    public double getFrequency() {
        return frequency;
    }
}
