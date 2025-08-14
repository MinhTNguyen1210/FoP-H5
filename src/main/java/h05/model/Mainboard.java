package h05.model;

import h05.Configuration;

/**
 * Creates a new {@link Mainboard} interface extends the {@link Component} and the {@link Configuration} interfaces
 */
public interface Mainboard extends Component, Configuration {
    /**
     * Adds a CPU to the mainboard.
     *
     * @param cpu  the CPU to be added.
     * @return     return true if the CPU is successfully added, otherwise false
     */
    boolean addCPU (CPU cpu);

    /**
     * Adds a memory to the mainboard.
     *
     * @param memory  the memory to be added
     * @return        return true if the memory is successfully added, otherwise false
     */
    boolean addMemory (Memory memory);

    /**
     * Adds a peripheral to the mainboard.
     *
     * @param peripheral  the peripheral to be added
     * @return            return true if the peripheral is successfully added, otherwise false
     */
    boolean addPeripheral (Peripheral peripheral);
}
