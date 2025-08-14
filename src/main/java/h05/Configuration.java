package h05;

/**
 * Creates a new {@link Configuration} interface.
 */
public interface Configuration {
    /**
     * Rates the configuration using the provided ComponentRater.
     *
     * @param rater  the ComponentRater to rate the configuration.
     */
    void rateBy(ComponentRater rater);
}
