package h05;

import h05.model.CPU;
import h05.model.Mainboard;
import h05.model.Memory;
import h05.model.Peripheral;

/**
 * Creates a new {@link TotalCostRater} class implements the {@link ComponentRater} interface.
 */
public class TotalCostRater implements ComponentRater{
    private double cost;

    /**
     * Consumes and updates the total cost based on a Mainboard component.
     *
     * @param mainboard  the Mainboard component to be consumed and rated.
     */
    @Override
    public void consumeMainboard(Mainboard mainboard) {
        cost += mainboard.getPrice();
    }

    /**
     * Consumes and updates the total cost based on a CPU component.
     *
     * @param cpu   the CPU component to be consumed and rated.
     */
    @Override
    public void consumeCPU(CPU cpu) {
        cost += cpu.getPrice();
    }

    /**
     * Consumes and updates the total cost based on a Peripheral component.
     * @param peripheral   the Peripheral component to be consumed and rated.
     */
    @Override
    public void consumePeripheral(Peripheral peripheral) {
        cost += peripheral.getPrice();
    }

    /**
     * Consumes and updates the total cost based on a Memory component.
     * @param memory   the Memory component to be consumed and rated.
     */
    @Override
    public void consumeMemory(Memory memory) {
        cost += memory.getPrice();
    }

    /**
     * Retrieves the total cost of the configuration.
     *
     * @return   return the total cost of the configuration.
     */
    public double getTotalPrice(){
        return cost;
    }
}
