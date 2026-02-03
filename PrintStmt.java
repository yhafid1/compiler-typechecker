public class PrintStmt extends Stmt {
    private ExprList exprs;
    
    public PrintStmt(ExprList exprs) {
        this.exprs = exprs;
    }
    
    @Override
    public String toString(int t) {
        return getTabs(t) + "print(" + exprs.toString(0) + ");\n";
    }
}