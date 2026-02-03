// function call stmts

public class CallStmt extends Stmt {
    private String functionName;
    private ArgList args;
    
    public CallStmt(String functionName, ArgList args) {
        this.functionName = functionName;
        this.args = args;
    }
    
    @Override
    public String toString(int t) {
        
        return getTabs(t) + functionName + "(" + args.toString(0) + ");\n";
    }
}