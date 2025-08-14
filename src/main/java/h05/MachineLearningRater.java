package h05;

import h05.model.*;

/**
 * Creates a new {@link MachineLearningRater} class implements the {@link ComponentRater} interface.
 */
public class MachineLearningRater implements ComponentRater {
    private int totalCapacity;
    private int numberOfTPUs;

    /**
     * Consumes and updates the total capacity based on a Mainboard component.
     *
     * @param mainboard  the Mainboard component to be consumed and rated.
     */
    @Override
    public void consumeMainboard(Mainboard mainboard) {
        totalCapacity += mainboard.getPrice();
    }

    /**
     * Consumes and updates the total capacity based on a CPU component.
     *
     * @param cpu   the CPU component to be consumed and rated.
     */
    @Override
    public void consumeCPU(CPU cpu) {
        totalCapacity += cpu.getNumberOfCores();
    }

    /**
     * Consumes and updates the total capacity based on a Memory component.
     *
     * @param memory   the Memory component to be consumed and rated.
     */
    @Override
    public void consumeMemory(Memory memory) {
        totalCapacity += memory.getCapacity();
    }

    /**
     * Consumes and updates the number of TPUs based on a Peripheral component.
     *
     * @param peripheral   the Peripheral component to be consumed and rated.
     */
    @Override
    public void consumePeripheral(Peripheral peripheral) {
        if (peripheral.getPeripheralType() == PeripheralType.TPU){
            numberOfTPUs++;
        }
    }

    /**
     * Evaluates the system regarding machine learning capabilities and returns a score.
     *
     * @param modelSize    the size of the learning algorithm's model.
     * @return             the score calculated based on the total capacity and number of TPUs.
     */
    public double checkModel(int modelSize) {
        double tpuFactor = 100 - (100 - 1) * Math.pow(1.02, -numberOfTPUs);
        return (totalCapacity / (double) modelSize) * tpuFactor;
    }
}
