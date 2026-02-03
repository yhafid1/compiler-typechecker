// base class for all expression nodes

public abstract class Expr extends Token {
    @Override
    public abstract String toString(int t);

    @Override
public final String toString() {
    return toString(0);
}

}
