package boardgames.utility;

/**
 * This abstract class can be used to decorate the Pair.
 * @param <X> the x coordinate of the Pair
 * @param <Y> the y coordinate of the Pair
 */
public abstract class PairDecorator<X, Y> implements Pair<X, Y> {

    private final Pair<X, Y> decorated;

    /**
     * @param pair
     */
    public PairDecorator(final Pair<X, Y> pair) {
        this.decorated = pair;
    }

    public X getX() {
        return this.decorated.getX();
    }

    public Y getY() {
        return this.decorated.getY();
    }

    public int hashCode() {
        return this.decorated.hashCode();
    }

    public boolean equals(Object obj) {
        return this.decorated.equals(obj);
    }

    public String toString() {
        return this.decorated.toString();
    }
}
