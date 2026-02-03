//type casting operations

public class CastExpr extends Expr {
    private String type;
    private Expr operand;
    
    public CastExpr(String type, Expr operand) {
        this.type = type;
        this.operand = operand;
    }
    
    @Override
    public String toString(int t) {
    
        return "(" + type + ")" + "(" + operand.toString(0) + ")";
    }
}