package h05.model;

public class PurchasedComponent implements Component {
    private double price;

    /**
     * Creates a new {@link PurchasedComponent} class implements the {@link Component} interface with the given parameter
     *
     * @param price   the fixed price or the pre-defined price of the component.
     */
    public PurchasedComponent(double price){
        this.price = price;
    }

    /**
     * Retrieves the price of the component.
     * @return     return the fixed/ pre-defined price of the component
     */
    @Override
    public double getPrice() {
        return price;
    }
}
