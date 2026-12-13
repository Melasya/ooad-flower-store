package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it.
 * Subclasses only say what they add to the price and to the description.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        this.item = item;
    }

    /** Extra cost of this decoration. */
    protected abstract double extraPrice();

    /** Text this decoration adds to the description. */
    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}
