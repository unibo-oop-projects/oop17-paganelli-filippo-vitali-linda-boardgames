package boardgames.utility;

public abstract class PairDecorator<X, Y> implements Pair<X, Y> {

    protected final Pair<X, Y> decorated;
    
    public PairDecorator(Pair<X, Y> pair) {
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
