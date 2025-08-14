package h05;

import h05.model.CPU;
import h05.model.Mainboard;
import h05.model.Memory;
import h05.model.Peripheral;

/**
 * Creates a new {@link ComponentRater} interface.
 */
public interface ComponentRater {
    /**
     * Consumes and rates a Mainboard component.
     *
     * @param mainboard  the Mainboard component to be consumed and rated.
     */
    void consumeMainboard(Mainboard mainboard);

    /**
     * Consumes and rates a CPU component.
     *
     * @param cpu   the CPU component to be consumed and rated.
     */
    void consumeCPU(CPU cpu);

    /**
     * Consumes and rates a Memory component.
     *
     * @param memory   the Memory component to be consumed and rated.
     */
    void consumeMemory(Memory memory);

    /**
     * Consumes and rates a Peripheral component.
     *
     * @param peripheral   the Peripheral component to be consumed and rated.
     */
    void consumePeripheral(Peripheral peripheral);
}
