// return statements w or w/o expr

public class ReturnStmt extends Stmt {
    private Expr expr;  
    
    public ReturnStmt(Expr expr) {
        this.expr = expr;
    }
    
    @Override
    public String toString(int t) {
        if (expr == null) {
           
            return getTabs(t) + "return;\n";
        } else {
            
        return getTabs(t) + "return " + expr.toString(0) + ";\n";        }
    }
}