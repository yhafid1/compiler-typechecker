//assingnment statements, expr to name/array 
public class AssignStmt extends Stmt {
    private Name name;
    private Expr expr;
    
    public AssignStmt(Name name, Expr expr) {
        this.name = name;
        this.expr = expr;
    }
    
    @Override
public String toString(int t) {
    String nameStr = name.toString(0);
    
    
    if (nameStr.startsWith("(name: ") && nameStr.endsWith(")")) {
        nameStr = nameStr.substring(7, nameStr.length() - 1);
    }
    
return getTabs(t) + nameStr + " = " + expr.toString(0) + ";\n";}
}