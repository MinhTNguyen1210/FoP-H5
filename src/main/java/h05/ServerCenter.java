package h05;

import h05.model.Mainboard;

public class ServerCenter implements Configuration {
    private static final int MAX_MAINBOARDS = 10000;
    private Mainboard[] mainboards;
    private int mainboardCount;

    /**
     * Creates a new {@link ServerCenter} class implements the {@link Configuration} interface
     * with an array to hold mainboards and initializes mainboard count.
     */
    public ServerCenter(){
        this.mainboards = new Mainboard[MAX_MAINBOARDS];
        this.mainboardCount = 0;
    }

    /**
     * Adds a mainboard to the ServerCenter, ensuring it does not exceed the maximum capacity.
     *
     * @param mainboard    the Mainboard to be added.
     */
    public void addMainboard(Mainboard mainboard){
        if (mainboardCount < MAX_MAINBOARDS){
            mainboards[mainboardCount] = mainboard;
            mainboardCount++;
        }else {
            System.out.println("Server Center is at maximal capacity. You can not add more mainboards.");
        }
    }

    /**
     * Forwards or delegates the rating process to each mainboard in the ServerCenter.
     *
     * @param rater  the ComponentRater to rate the configuration.
     */
    @Override
    public void rateBy(ComponentRater rater) {
        for (int i=0; i<mainboardCount; i++){
            mainboards[i].rateBy(rater);
        }
    }
}
