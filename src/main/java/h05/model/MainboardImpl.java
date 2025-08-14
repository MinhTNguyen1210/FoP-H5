package h05.model;

import h05.ComponentRater;

public class MainboardImpl extends PurchasedComponent implements Mainboard {
    private Socket socket;
    private CPU cpu;
    private Memory[] memories;
    private Peripheral[] peripherals;

    /**
     * Creates a new {@link MainboardImpl} class extends the {@link PurchasedComponent} class
     * and implements the {@link Mainboard} interface with the given parameter
     *
     * @param socket                       the socket of the mainboard
     * @param numberOfMemorySlots          the number of memory slots on the mainboard
     * @param numberOfPeripheralSlots      the number of peripheral slots on the mainboard
     * @param price                        the price for the mainboard
     */

    public MainboardImpl(Socket socket, int numberOfMemorySlots, int numberOfPeripheralSlots, double price){
        super(price);
        this.socket = socket;
        this.memories = new Memory[numberOfMemorySlots];
        this.peripherals = new Peripheral[numberOfPeripheralSlots];
    }

    /**
     * Adds a CPU to the mainboard
     *
     * @param cpu  the CPU to be added.
     * @return     return true if the CPU fulfills the condition and is successfully added, otherwise false
     */
    @Override
    public boolean addCPU(CPU cpu) {
        if (cpu != null && this.cpu == null && cpu.getSocket() == socket){
            this.cpu = cpu;
            return true;
        }
        return false;
    }

    /**
     * Adds a memory to the mainboard
     *
     * @param memory  the memory to be added
     * @return        return true if the memory fulfills the condition and is successfully added, otherwise false
     */
    @Override
    public boolean addMemory(Memory memory) {
       for (int i=0; i< memories.length; i++){
           if (memories[i] == null){
               memories[i] = memory;
               return true;
           }
       }
       return false;
    }

    /**
     * Adds a peripheral to the mainboard
     *
     * @param peripheral  the peripheral to be added
     * @return      return true if the peripheral fulfills the condition and is successfully added, otherwise false
     */
    @Override
    public boolean addPeripheral(Peripheral peripheral) {
        for (int i=0; i< peripherals.length; i++){
            if (peripherals[i] == null){
                peripherals[i] = peripheral;
                return true;
            }
        }
        return false;
    }

    /**
     * Rates the mainboard and its components using the provided ComponentRater
     *
     * @param rater  the ComponentRater to rate the components
     */

    @Override
    public void rateBy(ComponentRater rater) {
        rater.consumeMainboard(this);
        if (cpu != null){
            rater.consumeCPU(cpu);
        }
        for (Memory memory : memories){
            if (memory != null){
                rater.consumeMemory(memory);
            }
        }
        for (Peripheral peripheral : peripherals){
            if (peripheral != null){
                rater.consumePeripheral(peripheral);
            }
        }
    }
}
