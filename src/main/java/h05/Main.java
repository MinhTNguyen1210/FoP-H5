package h05;

import h05.model.*;
import org.tudalgo.algoutils.student.test.StudentTestUtils;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {

        //Creating component for the following configuration
        /**
         * A mainboard with an AM4 socket, two memory slots, and two peripheral slots, costing 100 euros.
         * A processor with an AM4 socket, ten cores, a frequency of 3.3 gigahertz, and a price of 300 euros.
         * A memory with eight gigabytes and a price of 60 euros.
         * A graphics card with a price of 300 euros.
         */
        Mainboard mainboard = new MainboardImpl(Socket.AM4, 2,2, 100);
        CPU cpu = new CPUImpl(Socket.AM4, 10, 3.3, 300);
        Memory memory = new MemoryImpl((char) 8, 60);
        Peripheral gpu = new PeripheralImpl(PeripheralType.GPU,300);

        // Adding components to the mainboard
        mainboard.addCPU(cpu);
        mainboard.addPeripheral(gpu);
        mainboard.addMemory(memory);

        // Evaluating this configuration with TotalCostRater
        TotalCostRater totalCostRater = new TotalCostRater();
        mainboard.rateBy(totalCostRater);
        double totalCost = totalCostRater.getTotalPrice();

        // Evaluating this configuration with MachineLearningRater
        MachineLearningRater machineLearningRater = new MachineLearningRater();
        mainboard.rateBy(machineLearningRater);
        double machineLearningScore = machineLearningRater.checkModel(100);

        // Manually determining reference values
        double referenceTotalCost = 760;
        double referenceMaschineLearningScore = (8 / 100.0) * (100 - (100-1) * Math.pow(1.02, 0));

        //Testing
        StudentTestUtils.testWithinRange(referenceTotalCost,referenceTotalCost,totalCost);
        StudentTestUtils.testWithinRange(0, Double.POSITIVE_INFINITY, machineLearningScore);

    }
}
