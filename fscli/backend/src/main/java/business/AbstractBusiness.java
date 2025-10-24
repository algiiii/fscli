package business;

public abstract class AbstractBusiness {

    protected AbstractBusiness() {
    }

    @Override
    public abstract String toString();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}

