//class for unary expr

public class UnaryExpr extends Expr {
    private String operator;  // "~", "-", "+"
    private Expr operand;
    
    public UnaryExpr(String operator, Expr operand) {
        this.operator = operator;
        this.operand = operand;
    }
    
    @Override
    public String toString(int t) {
        // Format: op(operand)
        return operator + "(" + operand.toString(0) + ")";
    }
}
