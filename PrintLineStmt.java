//printline output statements 

public class PrintLineStmt extends Stmt {
    private ExprList exprs;
    
    public PrintLineStmt(ExprList exprs) {
        this.exprs = exprs;
    }
    
    @Override
    public String toString(int t) {
        return getTabs(t) + "printline(" + exprs.toString(0) + ");\n";
    }
}