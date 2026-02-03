//clsas for all binary expr

public class BinExpr extends Expr {
    private Expr left;
    private String operator;
    private Expr right;
    
    public BinExpr(Expr left, String operator, Expr right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }
    
    @Override
    public String toString(int t) {
        // Wrap the ENTIRE binary expression in parentheses
        return "(" + left.toString(0) + " " + operator + " " + right.toString(0) + ")";
    }
}