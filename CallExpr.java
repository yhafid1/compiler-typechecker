//function call expr 

public class CallExpr extends Expr {
    private String functionName;
    private ArgList args;
    
    public CallExpr(String functionName, ArgList args) {
        this.functionName = functionName;
        this.args = args;
    }
    
    @Override
    public String toString(int t) {
        // Format: funcName(args)
        return functionName + "(" + args.toString(0) + ")";
    }
}
